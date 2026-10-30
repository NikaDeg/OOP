public class LibraryMain {
    public static void main(String[] args){
        Book book1 = new Book("Harry Potter", "J. Rowling", 2005);
        Book book2 = new Book("smth", "someone", 2000);
        Library library = new Library();

        library.addBook(book1);
        library.addBook(book2);

        library.displayBooks();

        library.findBooksByAuthor("someone");

        book1.addReview("very good");
        book1.addReview("so good");
        book2.addReview("not good");

        book1.setRating(4.5);
        book1.setRating(3.4);
        book2.setRating(2.5);
        book2.setRating(1.4);

        library.getAverageBookRating();

        Book top = library.getMostReviewedBook();
        System.out.println("Most reviewed: " + top.getTitle());

        Book borrowed = library.borrowBook("Harry Potter");
        System.out.println("Available: " + library.isBookAvailable("Harry Potter"));
        library.returnBook(borrowed);
        System.out.println("Available: " + library.isBookAvailable("Harry Potter"));

        library.displayBooks();
    }
}
