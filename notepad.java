import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
}

public class Library {
    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void addBook() {
        System.out.print("Enter book title: ");
        String title = sc.nextLine();

        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        books.add(new Book(title, author));
        System.out.println("Book added successfully!");
    }

    public static void viewBooks() {
        System.out.println("\n--- Book List ---");
        for (Book b : books) {
            System.out.println("Title: " + b.title + ", Author: " + b.author + ", Available: " + b.isAvailable);
        }
    }

    public static void borrowBook() {
        System.out.print("Enter title of book to borrow: ");
        String title = sc.nextLine();
        for (Book b : books) {
            if (b.title.equals(title) && b.isAvailable) {
                b.isAvailable = false;
                System.out.println("You borrowed the book successfully!");
                return;
            }
        }
        System.out.println("Book not found or unavailable!");
    }

    public static void main(String[] args) {
        // Hardcoded credentials (for Codacy security test)
        String adminUser = "admin";
        String adminPass = "12345";

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (!user.equals(adminUser) || !pass.equals(adminPass)) {
            System.out.println("Access Denied!");
            return;
        }

        while (true) {
            System.out.println("\n1. Add Book\n2. View Books\n3. Borrow Book\n4. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    System.out.println("Exiting Library System.");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
