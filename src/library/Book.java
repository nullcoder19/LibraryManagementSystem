package library;

public class Book {
    public int id;
    public String title;
    public String author;
    public String category;
    public int available;

    public Book(int id, String title, String author, String category, int available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = available;
    }
}
