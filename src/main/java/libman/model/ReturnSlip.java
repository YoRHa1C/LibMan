package libman.model;

import java.math.BigDecimal;
import java.util.Date;

public class ReturnSlip {
    private String returnSlipID;
    private ReaderCard card;
    private Staff staff; // Who processed the return (e.g., LibraryStaff)
    private Date returnDate;
    private BigDecimal totalFineAmount;

    // Default constructor
    public ReturnSlip() {
        this.totalFineAmount = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getReturnSlipID() { return returnSlipID; }
    public void setReturnSlipID(String returnSlipID) { this.returnSlipID = returnSlipID; }
    public ReaderCard getCard() { return card; }
    public void setCard(ReaderCard card) { this.card = card; }
    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public BigDecimal getTotalFineAmount() { return totalFineAmount; }
    public void setTotalFineAmount(BigDecimal totalFineAmount) { this.totalFineAmount = totalFineAmount; }
}
