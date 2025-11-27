public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
    }

    
    public boolean lend() {
        if (available) {
            available = false;
            timesLoaned++;
            return true;
        }
        return false;
    }

    public void returnBook() {
        available = true;
    }

    
    public String getTitle() { 
        return title; }
    public String getIsbn() { 
        return isbn; }
    public String getAuthor() { 
        return author; }
    public boolean isAvailable() { 
        return available; 
    }
    public int getTimesLoaned() {
        return timesLoaned; 
    }

    @Override
    public String toString() {
        return "['" + title + "' por " + author + " (ISBN: " + isbn + ") - " + (available ? "DISPONIBLE" : "PRESTADO") + "]";
    }
}
