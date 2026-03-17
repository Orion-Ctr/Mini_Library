public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien", 310, true);
        Book book2 = new Book("1984", "George Orwell", 328, true);
        Book book3 = new Book("Dune", "Frank Herbert", 412, false);

        // Test the methods
        System.out.println("--- Initial Library State ---");
        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        System.out.println("\n--- Testing Borrowing ---");
        book1.borrow();
        book3.borrow();

        System.out.println("\n--- State After Borrowing ---");
        book1.printInfo();

        System.out.println("\n--- Testing Returns ---");
        book1.returnBook();
        book1.printInfo();
    }
}