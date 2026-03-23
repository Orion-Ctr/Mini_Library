public class Reader {
    private String firstName;
    private String lastName;
    private int cardNumber;
    private int borrowedCount;

    public Reader(String firstName, String lastName, int cardNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cardNumber = cardNumber;
        this.borrowedCount = 0; // Starts at 0 [cite: 54]
    }

    public void printData() {
        System.out.println("Reader: " + firstName + " " + lastName + " | Card: " + cardNumber + " | Books Borrowed: " + borrowedCount);
    }

    public void increaseBorrowedCount() {
        this.borrowedCount++; // [cite: 55]
    }

    public void decreaseBorrowedCount() {
        if (this.borrowedCount > 0) {
            this.borrowedCount--; // [cite: 55]
        }
    }
}