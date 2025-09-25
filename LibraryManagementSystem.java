import java.util.ArrayList;

// Book class
class Book {
    int id;
    String title;
    boolean isIssued;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.isIssued = false; // initially the book is not issued
    }
}

// User class
class User {
    int id;
    String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

// Library class
class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    // Add book to library
    public void addBook(Book book) {
        books.add(book);
    }

    // Add user
    public void addUser(User user) {
        users.add(user);
    }

    // Issue book
    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (user == null) {
            System.out.println("User not found!");
            return;
        }
        if (!book.isIssued) {
            book.isIssued = true;
            System.out.println("Book '" + book.title + "' issued to " + user.name);
        } else {
            System.out.println("Book '" + book.title + "' is already issued!");
        }
    }

    // Return book
    public void returnBook(int bookId) {
        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (book.isIssued) {
            book.isIssued = false;
            System.out.println("Book '" + book.title + "' returned successfully!");
        } else {
            System.out.println("Book '" + book.title + "' was not issued!");
        }
    }

    // Helper methods to find book/user
    private Book findBook(int id) {
        for (Book b : books) {
            if (b.id == id) return b;
        }
        return null;
    }

    private User findUser(int id) {
        for (User u : users) {
            if (u.id == id) return u;
        }
        return null;
    }
}

// Main class to test issue and return features
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Adding some books
        library.addBook(new Book(1, "Java Programming"));
        library.addBook(new Book(2, "Python Basics"));

        // Adding users
        library.addUser(new User(101, "pravallika"));
        library.addUser(new User(102, "likitha"));

        // Test issue and return
        library.issueBook(1, 101); // Issue Java Programming to Alice
        library.issueBook(1, 102); // Try issuing already issued book
        library.returnBook(1);     // Return Java Programming
        library.returnBook(2);     // Try returning a book not issued
    }
}
