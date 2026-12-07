package exercise1;

public class Book {
    String title;
    String author;
    int pages;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void displayBookInfo() {
        System.out.println(
                title + " " + author + " " + pages
        );
    }
}
