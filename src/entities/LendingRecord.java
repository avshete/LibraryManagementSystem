package entities;

import java.time.LocalDate;
import java.util.UUID;

public class LendingRecord {

    public enum Status {
        ACTIVE,
        RETURNED
    }

    private String recordId;
    private String bookIsbn;
    private String patronId;
    private LocalDate checkoutDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Status status;

    // Constructor to initialize a lending record on checkout
    public LendingRecord(String bookIsbn, String patronId, LocalDate checkoutDate, LocalDate dueDate) {
        this.recordId = UUID.randomUUID().toString();
        this.bookIsbn = bookIsbn;
        this.patronId = patronId;
        this.checkoutDate = checkoutDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.status = Status.ACTIVE;
    }

    // Getters and Setters
    public String getRecordId() {
        return recordId;
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public String getPatronId() {
        return patronId;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public Status getStatus() {
        return status;
    }

    // Method to mark the book as returned
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.status = Status.RETURNED;
    }

    @Override
    public String toString() {
        return "LendingRecord {" +
                "RecordId='" + recordId + '\'' +
                ", Book ISBN='" + bookIsbn + '\'' +
                ", Patron ID='" + patronId + '\'' +
                ", Checkout Date=" + checkoutDate +
                ", Due Date=" + dueDate +
                ", Return Date=" + returnDate +
                ", Status=" + status +
                '}';
    }
}
