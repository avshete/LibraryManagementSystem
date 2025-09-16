package factory;


import entities.Book;

public class BookFactory {

    // Factory method to create Book objects
    public static Book createBook(String title, String author, String isbn, int publicationYear) {
        // Add any validation or preprocessing here if needed
        return new Book(title, author, isbn, publicationYear);
    }
}
