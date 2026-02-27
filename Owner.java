class Owner extends Person {

    Owner(int id, String name, String password) {
        super(id, name, password);
    }

    void addBook(Library library, Book book) {
        library.addBook(book);
        System.out.println("Book added successfully by " + name);
    }
}