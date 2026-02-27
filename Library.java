import java.util.ArrayList;

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    void displayAvailableBooks() {
        boolean found = false;

        for (Book b : books) {
            if (b.isAvailable) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }

    void displayBorrowedBooks() {
        boolean found = false;

        for (Book b : books) {
            if (!b.isAvailable) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No borrowed books.");
        }
    }

    Book findBookById(int id) {
        for (Book b : books) {
            if (b.id == id)
                return b;
        }
        return null;
    }
}