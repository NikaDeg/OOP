import model.Book;
import model.LibraryMember;
import system.Library;

public class Main {
    private static void printBorrowedBooks(LibraryMember member) {
        System.out.println("Borrowed books by " + member.getName() + ":");
        for (Book book : member.getBorrowedBooks()) {
            System.out.println("Book: " + book.getAuthor() + " " + book.getTitle());
        }
    }
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("Title1","Author1", "426");
        Book book2 = new Book("Title2","Author2", "454");
        Book book3 = new Book("Title3","Author3", "766");
        Book book4 = new Book("Title4","Author4", "980");
        Book book5 = new Book("Title5","Author5", "231");

        LibraryMember member1 = new LibraryMember("Rio");
        LibraryMember member2 = new LibraryMember("Roni");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);

        library.addMember(member1);
        library.addMember(member2);

        library.borrowBook(member1, book1);
        library.borrowBook(member2, book2);

        printBorrowedBooks(member1);
        printBorrowedBooks(member2);

        library.getBooks();

        library.returnBook(member2, book2);

        printBorrowedBooks(member2);

        library.getBooks();


        //for task 3:

        library.reserveBook(member1, book3);
        library.reserveBook(member2, book3);
        library.displayReservedBooks(member1);

        library.cancelReservation(member2, book3);
        library.cancelReservation(member1, book3);
        library.displayReservedBooks(member1);

    }
}