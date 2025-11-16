package libman.model;

public class ManagementStaff extends Staff {
    private String rank;

    // Default constructor
    public ManagementStaff() {
        super();
    }

    // Getter and Setter
    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }
}