package libman.model;

import libman.model.ulti.RoleType;

import java.util.Date;

public abstract class Staff {
    private String accountID;
    private String username;
    private String password; // In a real system, this would be a hash
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private RoleType role;
    private String note;
    private String position;
    private Date hireDate;

    // Default constructor
    public Staff() {}

    // Getters and Setters
    public String getAccountID() { return accountID; }
    public void setAccountID(String accountID) { this.accountID = accountID; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public RoleType getRole() { return role; }
    public void setRole(RoleType role) { this.role = role; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
}