public class Rectangle extends Shape{
    private double length;
    private double width;
    private double area;


    public Rectangle(double length,double width, String color){
        super(color);
        this.length = length;
        this.width = width;
    }
    @Override
    public double calculateArea() {
        area = length*width;
        return area;
    }

    @Override
    public String toString() {
        return "Area of "+ getColor() + " Rectangle with length " + length + " and width " + width + " : " + calculateArea() ;
    }
}
