package libman.model;

import java.util.Date;

public class LoanSlip {
    private String loanSlipID;
    private ReaderCard card; // Which reader's card is used
    private Staff staff; // Who executed the loan (e.g., LibraryStaff)
    private Date loanDate;
    private Date dueDate;

    // Default constructor
    public LoanSlip() {}

    // Getters and Setters
    public String getLoanSlipID() { return loanSlipID; }
    public void setLoanSlipID(String loanSlipID) { this.loanSlipID = loanSlipID; }
    public ReaderCard getCard() { return card; }
    public void setCard(ReaderCard card) { this.card = card; }
    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }
    public Date getLoanDate() { return loanDate; }
    public void setLoanDate(Date loanDate) { this.loanDate = loanDate; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
}