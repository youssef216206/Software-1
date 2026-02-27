class Customer extends Person {

    Customer(int id, String name, String password) {
        super(id, name, password);
    }

    void borrowBook(Library library, int bookId) {
        Book book = library.findBookById(bookId);
        if (book != null && book.isAvailable) {
            book.isAvailable = false;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book not available.");
        }
    }

    void returnBook(Library library, int bookId) {
        Book book = library.findBookById(bookId);
        if (book != null && !book.isAvailable) {
            book.isAvailable = true;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid return.");
        }
    }
}
