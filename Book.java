class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    void display() {
        System.out.println(id + " - " + title + " by " + author +
                " | " + (isAvailable ? "Available" : "Borrowed"));
    }
}
