package library;

public class Main {

    public static void main(String[] args) {
        Book book1 = new Book(1, "Atomic Habits", "James Clear",1);

        book1.returnBook();
        book1.borrowBook();
        book1.returnBook();
        book1.addCopies(-1);
        book1.addCopies(10);

    }
}
