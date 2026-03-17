public class Book {
    private String title;
    private String author;
    private int pageCount;
    private boolean available;


    public Book(String title, String author, int pageCount, boolean available) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.available = available;
    }

    public void printInfo() {
        System.out.println("Title: " + title + " | Author: " + author +
                " | Pages: " + pageCount + " | Available: " + available);
    }

    public void borrow() {
        if (available) {
            available = false;
            System.out.println("You have successfully borrowed: " + title);
        } else {
            System.out.println("Sorry, '" + title + "' is currently unavailable.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("You have successfully returned: " + title);
        } else {
            System.out.println("'" + title + "' was not borrowed.");
        }
    }
}