public class Circle extends Shape {
    private double radius;
    private double area;

    public Circle (double radius, String color){
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        area = Math.PI * Math.pow(radius,2);
        return area;
    }

    @Override
    public String toString() {
        return "Area of " + getColor() +" Circle with radius " + radius + " : " + calculateArea() ;
    }
}
