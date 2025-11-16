package libman.DAO;


import libman.model.Reader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

/**
 * DAO for managing Reader entity persistence.
 * Configured to use an H2 in-memory database for quick setup.
 */
public class ReaderDAO {

    // Configuration for H2 embedded database (in-memory mode)
    // DB_CLOSE_DELAY=-1 keeps the database open as long as the JVM is running
    private static final String JDBC_URL = "jdbc:h2:mem:libman_db;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    // Flag to ensure schema creation runs only once
    private static volatile boolean dbInitialized = false;

    // Static block to ensure the H2 driver is loaded
    static {
        try {
            Class.forName("org.h2.Driver");
            System.out.println("H2 Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("FATAL: H2 Driver not found. Ensure the H2 JAR is in your classpath.");
            throw new RuntimeException("H2 Driver not found.", e);
        }
    }

    /**
     * Helper method to establish a database connection.
     */
    private Connection getConnection() throws SQLException {
        // Run schema initialization if it hasn't happened yet
        if (!dbInitialized) {
            initializeDatabase();
        }
        return java.sql.DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
    }

    /**
     * Creates the database tables for Reader and ReaderCard if they do not exist.
     * This ensures the application can run without manual schema setup.
     */
    private void initializeDatabase() {
        synchronized (ReaderDAO.class) {
            if (dbInitialized) return;

            System.out.println("--- Starting H2 in-memory database schema initialization ---");

            String createReaderTable = "CREATE TABLE IF NOT EXISTS Reader ("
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

            String createReaderCardTable = "CREATE TABLE IF NOT EXISTS ReaderCard ("
                    + "CardID VARCHAR(255) PRIMARY KEY,"
                    + "Reader_AccountID VARCHAR(255) NOT NULL,"
                    + "RegistrationDate DATE NOT NULL,"
                    + "Status VARCHAR(50) NOT NULL,"
                    + "FOREIGN KEY (Reader_AccountID) REFERENCES Reader(AccountID)"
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
     * Saves a new Reader record to the database.
     */
    public void save(Reader reader) throws SQLException {
        // Note: Removed Note column insertion as it's not set in the controller
        String sql = "INSERT INTO Reader (AccountID, Username, Password, FullName, Email, Phone, Address, Role, TrustScore, FinesOutstanding) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, reader.getAccountID());
            stmt.setString(2, reader.getUsername());
            stmt.setString(3, reader.getPassword());
            stmt.setString(4, reader.getFullName());
            stmt.setString(5, reader.getEmail());
            stmt.setString(6, reader.getPhone());
            stmt.setString(7, reader.getAddress());
            stmt.setString(8, reader.getRole().name()); // Store enum as String
            stmt.setDouble(9, reader.getTrustScore());
            stmt.setDouble(10, reader.getFinesOutstanding());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error saving Reader: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Retrieves a Reader by their unique AccountID.
     */
    public Optional<Reader> findById(String accountId) throws SQLException {
        String sql = "SELECT * FROM Reader WHERE AccountID = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, accountId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToReader(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Reader by ID: " + e.getMessage());
            throw e;
        }
        return Optional.empty();
    }

    /**
     * Retrieves a Reader by their unique Username.
     */
    public Optional<Reader> findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM Reader WHERE Username = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToReader(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Reader by Username: " + e.getMessage());
            throw e;
        }
        return Optional.empty();
    }

    /**
     * Helper method to map a ResultSet row to a Reader object.
     */
    private Reader mapResultSetToReader(ResultSet rs) throws SQLException {
        Reader reader = new Reader();
        reader.setAccountID(rs.getString("AccountID"));
        reader.setUsername(rs.getString("Username"));
        reader.setPassword(rs.getString("Password"));
        reader.setFullName(rs.getString("FullName"));
        reader.setEmail(rs.getString("Email"));
        reader.setPhone(rs.getString("Phone"));
        reader.setAddress(rs.getString("Address"));
        reader.setRole(Reader.RoleType.valueOf(rs.getString("Role")));
        reader.setNote(rs.getString("Note"));
        reader.setTrustScore(rs.getDouble("TrustScore"));
        reader.setFinesOutstanding(rs.getDouble("FinesOutstanding"));
        return reader;
    }
}