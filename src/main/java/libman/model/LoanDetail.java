package libman.model;

import com.example.Document;
import libman.model.ulti.ReturnStatus;

public class LoanDetail {
    private String loanDetailID;
    private LoanSlip loanSlip; // Reference to the parent slip
    private Document document; // The specific document loaned
    private ReturnStatus returnStatus;

    // Default constructor
    public LoanDetail() {}

    // Getters and Setters
    public String getLoanDetailID() { return loanDetailID; }
    public void setLoanDetailID(String loanDetailID) { this.loanDetailID = loanDetailID; }
    public LoanSlip getLoanSlip() { return loanSlip; }
    public void setLoanSlip(LoanSlip loanSlip) { this.loanSlip = loanSlip; }
    public com.example.Document getDocument() { return document; }
    public void setDocument(com.example.Document document) { this.document = document; }
    public ReturnStatus getReturnStatus() { return returnStatus; }
    public void setReturnStatus(ReturnStatus returnStatus) { this.returnStatus = returnStatus; }
}
