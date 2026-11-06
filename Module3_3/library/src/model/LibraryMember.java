package model;

import java.util.ArrayList;
import java.util.List;

public class LibraryMember {
    private String name;
    private int memberId;
    private static int count = 1;
    private List<Book> borrowedBooks = new ArrayList<>();
    private List<Book> reservedBooks = new ArrayList<>();


    public LibraryMember(String name){
        this.name = name;
        this.memberId = count;
        count++;
    }

    public String getName(){return name;}
    public int getMemberId(){return memberId;}
    public List<Book> getBorrowedBooks(){
        return borrowedBooks; }


    public void addReservedBook(Book book) { reservedBooks.add(book); }
    public void removeReservedBook(Book book) { reservedBooks.remove(book); }
    public boolean hasReservedBook(Book book) { return reservedBooks.contains(book); }
    public List<Book> getReservedBooks() { return reservedBooks; }
}
