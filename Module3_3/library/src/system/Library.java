package system;
import model.Book;
import model.LibraryMember;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<LibraryMember> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(LibraryMember member) {
        members.add(member);
    }

    public void getBooks(){
        System.out.println("All books in library: ");
        for (Book book : books){
            System.out.println("Book: " + book.getAuthor() +" " +  book.getTitle());
        }
    }

    public void borrowBook(LibraryMember member, Book book) {
        //from task 2
//        int indexOfBorrowedBook = books.indexOf(book);
//        member.getBorrowedBooks().add(books.get(indexOfBorrowedBook));
//        books.remove(book);
        //task 3 (with reservation)
        if (books.remove(book)) {
            if (book.isReserved()) {
                book.setReserved(false);
                member.removeReservedBook(book);
            }
            member.getBorrowedBooks().add(book);
            System.out.println(member.getName() + " borrowed " + book.getTitle() + " .");
        } else {
            System.out.println("not available");
        }
    }

    public void returnBook(LibraryMember member, Book book) {
        //from task 2

//        int indexOfBorrowedBook = member.getBorrowedBooks().indexOf(book);
//        books.add(member.getBorrowedBooks().get(indexOfBorrowedBook));
//        member.getBorrowedBooks().remove(book);
        //task 3 (with reservation)

        if (member.getBorrowedBooks().remove(book)) {
            books.add(book);
            System.out.println(member.getName() + " returned " + book.getTitle() + ".");
        } else {
            System.out.println(member.getName() + " no such a book ");
        }
    }

    public void reserveBook(LibraryMember member, Book book) {
        if (!book.isReserved()) {
            book.setReserved(true);
            member.addReservedBook(book);
            System.out.println("Book reserved");
        } else {
            System.out.println("already reserved");
        }
    }

    public void cancelReservation(LibraryMember member, Book book) {
        if (book.isReserved() && member.hasReservedBook(book)) {
            book.setReserved(false);
            member.removeReservedBook(book);
            System.out.println("Reservation canceled");
        } else {
            System.out.println("no such a book");
        }
    }

    public void displayReservedBooks(LibraryMember member) {
        System.out.println("Reserved by " + member.getName() + ":");
        for (Book book : member.getReservedBooks()) {
            System.out.println(book.getTitle());
        }
    }

}
