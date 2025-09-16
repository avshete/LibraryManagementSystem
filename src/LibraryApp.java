//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import entities.*;
import factory.BookFactory;
import factory.PatronFactory;
import strategy.*;

import java.util.List;
import java.util.Scanner;

public class LibraryApp {

    private Library library;
    private Scanner scanner;

    public LibraryApp() {
        library = new Library();
        scanner = new Scanner(System.in);
        addSampleData();
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: addBook(); break;
                case 2: addPatron(); break;
                case 3: searchBooks(); break;
                case 4: checkoutBook(); break;
                case 5: returnBook(); break;
                case 6: exit = true; break;
                default: System.out.println("Invalid option. Try again."); break;
            }
        }
        System.out.println("Exiting Library App. Goodbye!");
    }

    private void printMenu() {
        System.out.println("\nLibrary Management Menu:");
        System.out.println("1. Add Book");
        System.out.println("2. Add Patron");
        System.out.println("3. Search Books");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
        System.out.print("Select an option: ");
    }

    private void addBook() {
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author Name: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Publication Year: ");
        int year = Integer.parseInt(scanner.nextLine());

        Book book = BookFactory.createBook(title, author, isbn, year);
        library.addBook(book);
    }

    private void addPatron() {
        System.out.print("Enter Patron Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        Patron patron = PatronFactory.createPatron(name, email, phone);
        library.addPatron(patron);
    }

    private void searchBooks() {
        System.out.println("Search Books By:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. ISBN");
        System.out.print("Choose option: ");
        int option = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter search query: ");
        String query = scanner.nextLine();

        SearchStrategy strategy;
        switch (option) {
            case 1: strategy = new TitleSearchStrategy(); break;
            case 2: strategy = new AuthorSearchStrategy(); break;
            case 3: strategy = new IsbnSearchStrategy(); break;
            default:
                System.out.println("Invalid search option. Returning to menu.");
                return;
        }

        List<Book> results = library.searchBooks(strategy, query);
        if (results.isEmpty()) {
            System.out.println("No books found matching the criteria.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private void checkoutBook() {
        System.out.print("Enter ISBN of the book to checkout: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Patron ID: ");
        String patronId = scanner.nextLine();

        library.checkoutBook(isbn, patronId);
    }

    private void returnBook() {
        System.out.print("Enter ISBN of the book to return: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Patron ID: ");
        String patronId = scanner.nextLine();

        library.returnBook(isbn, patronId);
    }

    private void addSampleData() {
        // Fiction/Fantasy sample books
        library.addBook(BookFactory.createBook("The Hobbit", "J.R.R. Tolkien", "ISBN100", 1937));
        library.addBook(BookFactory.createBook("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "ISBN101", 1997));
        library.addBook(BookFactory.createBook("A Game of Thrones", "George R.R. Martin", "ISBN102", 1996));
        library.addBook(BookFactory.createBook("The Name of the Wind", "Patrick Rothfuss", "ISBN103", 2007));
        library.addBook(BookFactory.createBook("The Chronicles of Narnia", "C.S. Lewis", "ISBN104", 1950));
        library.addBook(BookFactory.createBook("Mistborn: The Final Empire", "Brandon Sanderson", "ISBN105", 2006));
        library.addBook(BookFactory.createBook("The Lies of Locke Lamora", "Scott Lynch", "ISBN106", 2006));
        library.addBook(BookFactory.createBook("Good Omens", "Neil Gaiman and Terry Pratchett", "ISBN107", 1990));
        library.addBook(BookFactory.createBook("The Way of Kings", "Brandon Sanderson", "ISBN108", 2010));

        // Sample Patrons
        library.addPatron(PatronFactory.createPatron("Amit Sharma", "amit.sharma@example.com", "9876543210"));
        library.addPatron(PatronFactory.createPatron("Priya Singh", "priya.singh@example.com", "9123456789"));
        library.addPatron(PatronFactory.createPatron("Rajesh Kumar", "rajesh.kumar@example.com", "9988776655"));
        library.addPatron(PatronFactory.createPatron("Neha Gupta", "neha.gupta@example.com", "9001234567"));
        library.addPatron(PatronFactory.createPatron("Sandeep Reddy", "sandeep.reddy@example.com", "9876501234"));

    }

    public static void main(String[] args) {
        LibraryApp app = new LibraryApp();
        app.start();
    }
}