package entities;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String patronId;
    private String name;
    private String email;
    private String phoneNumber;
    private List<String> borrowingHistory;  // List of past borrowed book ISBNs

    // Constructor
    public Patron(String patronId, String name, String email, String phoneNumber) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowingHistory = new ArrayList<>();
    }

    // Getters and Setters
    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<String> getBorrowingHistory() {
        return borrowingHistory;
    }

    // Add a book to borrowing history (optional, for records)
    public void addToBorrowingHistory(String isbn) {
        borrowingHistory.add(isbn);
    }

    // String representation of Patron
    @Override
    public String toString() {
        return "Patron {" +
                "PatronID='" + patronId + '\'' +
                ", Name='" + name + '\'' +
                ", Email='" + email + '\'' +
                ", Phone='" + phoneNumber + '\'' +
                ", Borrowing History=" + borrowingHistory +
                '}';
    }
}
