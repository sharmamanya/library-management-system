public class Book {
    private int id;
    private String bookTitle;
    private String author;
    private boolean isBorrowed;

    public Book(int id, String bookTitle, String author) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.author = author;
        this.isBorrowed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return isBorrowed; }

    public void setBorrowed(boolean borrowed) { isBorrowed = borrowed; }

}