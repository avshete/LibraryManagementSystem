package entities;

import strategy.SearchStrategy;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Library {

    private Map<String, Book> books;
    private Map<String, Patron> patrons;
    private List<LendingRecord> lendingRecords;

    public Library() {
        books = new HashMap<>();
        patrons = new HashMap<>();
        lendingRecords = new ArrayList<>();
    }

    // Book management methods
    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book with ISBN " + book.getIsbn() + " already exists.");
            return;
        }
        books.put(book.getIsbn(), book);
        System.out.println("Book added: " + book);
    }

    public void removeBook(String isbn) {
        if (!books.containsKey(isbn)) {
            System.out.println("Book with ISBN " + isbn + " not found.");
            return;
        }
        books.remove(isbn);
        System.out.println("Book with ISBN " + isbn + " removed.");
    }

    public void updateBook(Book book) {
        if (!books.containsKey(book.getIsbn())) {
            System.out.println("Book with ISBN " + book.getIsbn() + " not found.");
            return;
        }
        books.put(book.getIsbn(), book);
        System.out.println("Book updated: " + book);
    }

    public Book getBookByIsbn(String isbn) {
        return books.get(isbn);
    }

    // Patron management methods
    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getPatronId())) {
            System.out.println("Patron with ID " + patron.getPatronId() + " already exists.");
            return;
        }
        patrons.put(patron.getPatronId(), patron);
        System.out.println("Patron added: " + patron);
    }

    public void removePatron(String patronId) {
        if (!patrons.containsKey(patronId)) {
            System.out.println("Patron with ID " + patronId + " not found.");
            return;
        }
        patrons.remove(patronId);
        System.out.println("Patron with ID " + patronId + " removed.");
    }

    public void updatePatron(Patron patron) {
        if (!patrons.containsKey(patron.getPatronId())) {
            System.out.println("Patron with ID " + patron.getPatronId() + " not found.");
            return;
        }
        patrons.put(patron.getPatronId(), patron);
        System.out.println("Patron updated: " + patron);
    }

    public Patron getPatronById(String patronId) {
        return patrons.get(patronId);
    }

    public List<Book> searchBooks(SearchStrategy strategy, String query) {
        List<Book> bookList = books.values().stream().collect(Collectors.toList());
        return strategy.search(bookList, query);
    }

    public boolean isBookAvailable(String isbn) {
        if (!books.containsKey(isbn)) {
            return false;
        }
        return lendingRecords.stream()
                .noneMatch(record -> record.getBookIsbn().equals(isbn)
                        && record.getStatus() == LendingRecord.Status.ACTIVE);
    }

    // Checkout a book to a patron
    public boolean checkoutBook(String isbn, String patronId) {
        if (!isBookAvailable(isbn)) {
            System.out.println("Book with ISBN " + isbn + " is currently not available.");
            return false;
        }
        if (!patrons.containsKey(patronId)) {
            System.out.println("Patron with ID " + patronId + " does not exist.");
            return false;
        }
        LocalDate checkoutDate = LocalDate.now();
        LocalDate dueDate = checkoutDate.plusWeeks(2);  // Due in 2 weeks

        LendingRecord record = new LendingRecord(isbn, patronId, checkoutDate, dueDate);
        lendingRecords.add(record);

        System.out.println("Book checked out successfully:\n" + record);
        return true;
    }

    // Return a book from a patron
    public boolean returnBook(String isbn, String patronId) {
        Optional<LendingRecord> activeRecord = lendingRecords.stream()
                .filter(record -> record.getBookIsbn().equals(isbn)
                        && record.getPatronId().equals(patronId)
                        && record.getStatus() == LendingRecord.Status.ACTIVE)
                .findFirst();

        if (activeRecord.isEmpty()) {
            System.out.println("No active lending record found for book ISBN " + isbn +
                    " and patron ID " + patronId);
            return false;
        }

        activeRecord.get().markReturned(LocalDate.now());
        System.out.println("Book returned successfully:\n" + activeRecord.get());
        return true;
    }
}
