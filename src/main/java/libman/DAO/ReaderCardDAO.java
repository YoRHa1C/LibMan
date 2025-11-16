package libman.DAO;

import libman.model.Reader;
import libman.model.ReaderCard;
import libman.model.ulti.CardStatus;
import libman.model.ulti.RoleType; // Added for completeness, if needed elsewhere

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for managing ReaderCard entity persistence and the registration transaction.
 * Configured to use an H2 in-memory database.
 */
public class ReaderCardDAO {

    // Configuration for H2 embedded database (in-memory mode)
    private static final String JDBC_URL = "jdbc:h2:mem:libman_db;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    // Flag to ensure schema creation runs only once
    private static volatile boolean dbInitialized = false;

    /**
     * CRITICAL FIX: Ensures the H2 driver is loaded when this class is accessed,
     * resolving the "No suitable driver found" exception.
     */
    static {
        try {
            Class.forName("org.h2.Driver");
            System.out.println("H2 Driver successfully loaded by ReaderCardDAO.");
        } catch (ClassNotFoundException e) {
            System.err.println("FATAL ERROR: H2 Driver class not found. Check your pom.xml and WAR file contents.");
        }
    }

    /**
     * Helper method to establish a database connection and guarantee initialization.
     */
    private Connection getConnection() throws SQLException {
        // Run schema initialization if it hasn't happened yet, resolving "Table not found."
        if (!dbInitialized) {
            initializeDatabase();
        }
        return java.sql.DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
    }

    /**
     * Creates the database tables for READER and READERCARD if they do not exist.
     */
    private void initializeDatabase() {
        synchronized (ReaderCardDAO.class) {
            if (dbInitialized) return;

            System.out.println("--- Starting H2 in-memory database schema initialization ---");

            // Using uppercase table names for H2's default case-insensitive behavior.
            String createReaderTable = "CREATE TABLE IF NOT EXISTS READER ("
                    + "AccountID VARCHAR(255) PRIMARY KEY,"
                    + "Username VARCHAR(255) UNIQUE NOT NULL,"
                    + "Password VARCHAR(255) NOT NULL,"
                    + "FullName VARCHAR(255) NOT NULL,"
                    + "Email VARCHAR(255),"
                    + "Phone VARCHAR(255),"
                    + "Address VARCHAR(255),"
                    + "Role VARCHAR(50) NOT NULL,"
                    + "Note VARCHAR(255),"
                    + "TrustScore DOUBLE DEFAULT 100.0,"
                    + "FinesOutstanding DOUBLE DEFAULT 0.0"
                    + ");";

            String createReaderCardTable = "CREATE TABLE IF NOT EXISTS READERCARD ("
                    + "CardID VARCHAR(255) PRIMARY KEY,"
                    + "Reader_AccountID VARCHAR(255) NOT NULL,"
                    + "RegistrationDate DATE NOT NULL,"
                    + "Status VARCHAR(50) NOT NULL,"
                    + "FOREIGN KEY (Reader_AccountID) REFERENCES READER(AccountID)"
                    + ");";

            try (Connection conn = java.sql.DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
                 java.sql.Statement stmt = conn.createStatement()) {

                stmt.execute(createReaderTable);
                stmt.execute(createReaderCardTable);
                dbInitialized = true;
                System.out.println("--- H2 Database initialized successfully. ---");

            } catch (SQLException e) {
                System.err.println("Error creating H2 tables: " + e.getMessage());
                throw new RuntimeException("Failed to initialize embedded database schema.", e);
            }
        }
    }


    /**
     * Saves both the Reader and the associated ReaderCard in a single transaction.
     * @param reader The new Reader object to save.
     * @param card The new ReaderCard object to save.
     * @throws Exception if the transaction fails.
     */
    public void saveReaderAndCard(Reader reader, ReaderCard card) throws Exception {

        Connection conn = null;
        try {
            conn = getConnection(); // Guarantees table existence
            conn.setAutoCommit(false); // Start transaction

            // 1. Save the Reader
            saveReaderInTransaction(conn, reader);

            // 2. Save the ReaderCard
            saveCardInTransaction(conn, card);

            conn.commit(); // Commit transaction

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback on failure
                    System.err.println("Transaction rolled back.");
                } catch (SQLException rollbackEx) {
                    System.err.println("Error during rollback: " + rollbackEx.getMessage());
                }
            }
            System.err.println("Failed to complete Reader and Card registration: " + e.getMessage());
            // Re-throw as a more specific exception if needed, or wrap it
            throw new Exception("Registration failed due to a database error.", e);
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true); // Restore default
                conn.close();
            }
        }
    }

    /**
     * Retrieves all ReaderCards with the status PENDING_VERIFICATION for staff review.
     */
    public List<ReaderCard> findPendingCards() throws SQLException {
        List<ReaderCard> pendingCards = new ArrayList<>();
        // Query must use consistent uppercase table names
        String sql = "SELECT rc.*, r.FullName, r.Email, r.Phone FROM READERCARD rc JOIN READER r ON rc.Reader_AccountID = r.AccountID WHERE rc.Status = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, CardStatus.PENDING_VERIFICATION.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    // Create a partial Reader object with necessary fields for verification screen
                    Reader reader = new Reader();
                    reader.setAccountID(rs.getString("Reader_AccountID"));
                    reader.setFullName(rs.getString("FullName"));
                    reader.setEmail(rs.getString("Email"));
                    reader.setPhone(rs.getString("Phone"));

                    ReaderCard card = new ReaderCard();
                    card.setCardID(rs.getString("CardID"));
                    card.setReader(reader);
                    card.setRegistrationDate(rs.getDate("RegistrationDate"));
                    card.setStatus(CardStatus.valueOf(rs.getString("Status")));

                    pendingCards.add(card);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding pending cards: " + e.getMessage());
            throw e;
        }
        return pendingCards;
    }

    /**
     * Updates the status of a specific ReaderCard in the database.
     */
    public void updateCardStatus(String cardId, CardStatus newStatus) throws SQLException {
        String sql = "UPDATE READERCARD SET Status = ? WHERE CardID = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newStatus.name());
            stmt.setString(2, cardId);

            if (stmt.executeUpdate() == 0) {
                throw new SQLException("Updating card status failed, card ID not found: " + cardId);
            }
        } catch (SQLException e) {
            System.err.println("Error updating card status: " + e.getMessage());
            throw e;
        }
    }

    // --- Private Helper Methods for Transaction ---

    /**
     * Saves the Reader object within an existing transaction connection.
     */
    private void saveReaderInTransaction(Connection conn, Reader reader) throws SQLException {
        // Table name is READER
        String sql = "INSERT INTO READER (AccountID, Username, Password, FullName, Email, Phone, Address, Role, TrustScore, FinesOutstanding) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, reader.getAccountID());
            stmt.setString(2, reader.getUsername());
            stmt.setString(3, reader.getPassword());
            stmt.setString(4, reader.getFullName());
            stmt.setString(5, reader.getEmail());
            stmt.setString(6, reader.getPhone());
            stmt.setString(7, reader.getAddress());
            stmt.setString(8, reader.getRole().name());
            stmt.setDouble(9, reader.getTrustScore());
            stmt.setDouble(10, reader.getFinesOutstanding());

            if (stmt.executeUpdate() == 0) {
                throw new SQLException("Creating reader failed, no rows affected.");
            }
        }
    }

    /**
     * Saves the ReaderCard object within an existing transaction connection.
     */
    private void saveCardInTransaction(Connection conn, ReaderCard card) throws SQLException {
        // Table name is READERCARD
        String sql = "INSERT INTO READERCARD (CardID, Reader_AccountID, RegistrationDate, Status) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, card.getCardID());
            stmt.setString(2, card.getReader().getAccountID());
            stmt.setDate(3, new Date(card.getRegistrationDate().getTime()));
            stmt.setString(4, card.getStatus().name());

            if (stmt.executeUpdate() == 0) {
                throw new SQLException("Creating reader card failed, no rows affected.");
            }
        }
    }
}