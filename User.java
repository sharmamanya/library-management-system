public class User {
    private int id;
    private String name;
    private List<Book> borrowedBooks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public string getName() {
        return name;
    }

    public string getBorrowedBooks() {
        return borrowedBooks;
    }

    public void addBorrowedBooks(Book newBook) {
        borrowedBooks.add(newBook);
    }

}