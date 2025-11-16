package libman.model;

public class Reader {

    // ------------------------------------
    // 1. Attributes based on PlantUML Diagram
    // ------------------------------------
    private String accountID;
    private String username; // {Unique}
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private RoleType role; // Assuming RoleType is an Enum
    private String note;
    private double trustScore; // Using double for Number type
    private double finesOutstanding; // Using double for Number type

    // ------------------------------------
    // 2. Constructors
    // ------------------------------------

    /**
     * Default constructor.
     */
    public Reader() {
    }

    /**
     * Parameterized constructor for creating a complete Reader object.
     */
    public Reader(String accountID, String username, String password, String fullName, String email, String phone, String address, RoleType role, String note, double trustScore, double finesOutstanding) {
        this.accountID = accountID;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.role = role;
        this.note = note;
        this.trustScore = trustScore;
        this.finesOutstanding = finesOutstanding;
    }

    // ------------------------------------
    // 3. Getters and Setters
    // ------------------------------------

    public String getAccountID() {
        return accountID;
    }

    public void setAccountID(String accountID) {
        this.accountID = accountID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public double getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(double trustScore) {
        this.trustScore = trustScore;
    }

    public double getFinesOutstanding() {
        return finesOutstanding;
    }

    public void setFinesOutstanding(double finesOutstanding) {
        this.finesOutstanding = finesOutstanding;
    }

    // ------------------------------------
    // 4. Example Enum (Need to be defined separately)
    // ------------------------------------
    /**
     * Placeholder for the RoleType Enum mentioned in the diagram.
     * This should typically be defined in its own file (RoleType.java).
     */
    public enum RoleType {
        READER,
        LIBRARY_STAFF,
        MANAGEMENT_STAFF
        // Add other roles as necessary
    }
}