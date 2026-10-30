import java.util.ArrayList;
public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }

    public void displayBooks(){
        System.out.println("All books in the library: ");
        for (Book book : books){
            String author = book.getAuthor();
            String title = book.getTitle();
            int year = book.getYear();
            System.out.println("Author: "+ author +" Title: " + title + " Year: " + year);
        }
    }

    public void findBooksByAuthor(String auth){
        System.out.println("Details of books written by the specified author: " + auth);
        for (Book book : books ){
            if(book.getAuthor().equals(auth)){
                String title = book.getTitle();
                int year = book.getYear();
                System.out.println("Title: " + title + " Year: " + year);
            }
        }
    }

    public Book borrowBook(String title){
        for (Book book : books){
            if( book.getTitle().equals(title)){
                books.remove(book);
                return book;
            }
        }
        System.out.println("Not available");
        return null;
    }

    public void returnBook(Book book){
        books.add(book);
    }

    public boolean isBookAvailable(String title){
        for (Book book : books){
            if (book.getTitle().equals(title)) {
                return true;
            };
        }
        return false;
    }

    public double getAverageBookRating(){
        double sumOfAllRatings = 0;
        double averageRating = 0;
        int count = 0;
        for (Book book : books){
            for (int i = 0; i < book.getRatings().size(); i++){
                sumOfAllRatings += book.getRatings().get(i);
                count++;
            }
        }
        averageRating = sumOfAllRatings / count;
        System.out.println("Average rating: " + averageRating);
        return averageRating;
    }

    public Book getMostReviewedBook() {
        Book bookTop = null;
        for (Book book : books) {
            if (bookTop == null || book.getReviews().size() > bookTop.getReviews().size()) {
                bookTop = book;
            }
        }
        return bookTop;
    }

}
