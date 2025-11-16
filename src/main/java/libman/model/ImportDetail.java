package libman.model;

import com.example.Document;

public class ImportDetail {
    private String importDetailID;
    private ImportInvoice invoice; // Reference to the parent invoice
    private com.example.Document document; // The specific document type purchased
    private int quantity;

    // Default constructor
    public ImportDetail() {}

    // Getters and Setters
    public String getImportDetailID() { return importDetailID; }
    public void setImportDetailID(String importDetailID) { this.importDetailID = importDetailID; }
    public ImportInvoice getInvoice() { return invoice; }
    public void setInvoice(ImportInvoice invoice) { this.invoice = invoice; }
    public Document getDocument() { return document; }
    public void setDocument(Document document) { this.document = document; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}