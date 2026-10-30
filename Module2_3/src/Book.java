import java.util.ArrayList;

public class Book {
    private String title;
    private String author;
    private int year;
    private ArrayList<Double> ratings = new ArrayList<>();
    private ArrayList<String> reviews = new ArrayList<>();

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getYear(){
        return year;
    }

     public void setRating(double rating){
        ratings.add(rating);
     }
     public void addReview(String review){
       reviews.add(review);
     }
    public ArrayList<String> getReviews(){
        return  reviews;
    }
    public ArrayList<Double> getRatings(){
        return ratings;
    }

}
