package libman.model;

import libman.model.ulti.CardStatus;

import java.util.Date;

/**
 * Model class representing the physical/digital card associated with a Reader account.
 */
public class ReaderCard {
    private String cardID;
    private Reader reader; // 1-to-1 relationship
    private String photoUrl; // Assuming Image is stored as a URL/path
    private Date registrationDate;
    private CardStatus status;

    // Default constructor
    public ReaderCard() {}

    // Getters and Setters
    public String getCardID() { return cardID; }
    public void setCardID(String cardID) { this.cardID = cardID; }
    public Reader getReader() { return reader; }
    public void setReader(Reader reader) { this.reader = reader; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
    public Date getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }
    public CardStatus getStatus() { return status; }
    public void setStatus(CardStatus status) { this.status = status; }
}