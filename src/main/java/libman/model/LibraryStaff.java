package libman.model;

public class LibraryStaff extends Staff {
    private String workShift;

    // Default constructor
    public LibraryStaff() {
        super();
    }

    // Getter and Setter
    public String getWorkShift() { return workShift; }
    public void setWorkShift(String workShift) { this.workShift = workShift; }
}