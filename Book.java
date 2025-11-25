package workshop_1;

public class Book {
 
    private String title;
    private String author;
    private int year;


    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book Title: " + title + "\nAuthor: " + author + "\nYear: " + year;
    }

    public static void main(String[] args) {
        Book myBook = new Book("The Programmer", "Pramod kunwar", 1988);
        System.out.println(myBook);
    }
}
