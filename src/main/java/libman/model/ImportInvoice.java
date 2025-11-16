package libman.model;

import java.math.BigDecimal;
import java.util.Date;

public class ImportInvoice {
    private String invoiceID;
    private Staff staff; // Who processed the import
    private Supplier supplier;
    private Date importDate;
    private BigDecimal totalCost;

    // Default constructor
    public ImportInvoice() {
        this.totalCost = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getInvoiceID() { return invoiceID; }
    public void setInvoiceID(String invoiceID) { this.invoiceID = invoiceID; }
    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public Date getImportDate() { return importDate; }
    public void setImportDate(Date importDate) { this.importDate = importDate; }
    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }
}
