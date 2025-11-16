package libman.model;

import libman.model.ulti.DamageType;

import java.math.BigDecimal;

public class FineRecord {
    private String fineID;
    private LoanDetail loanDetail; // The specific item/loan detail the fine applies to
    private BigDecimal amount;
    private int overdueDays;
    private DamageType damageLevel;
    private String note;

    // Default constructor
    public FineRecord() {
        this.amount = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getFineID() { return fineID; }
    public void setFineID(String fineID) { this.fineID = fineID; }
    public LoanDetail getLoanDetail() { return loanDetail; }
    public void setLoanDetail(LoanDetail loanDetail) { this.loanDetail = loanDetail; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public int getOverdueDays() { return overdueDays; }
    public void setOverdueDays(int overdueDays) { this.overdueDays = overdueDays; }
    public DamageType getDamageLevel() { return damageLevel; }
    public void setDamageLevel(DamageType damageLevel) { this.damageLevel = damageLevel; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
