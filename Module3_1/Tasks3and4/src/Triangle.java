public class Triangle extends Shape {
    private double base;
    private double height;
    private double area;

    public Triangle(double base,double height, String color){
        super(color);
        this.base = base;
        this.height = height;
    }
    @Override
    public double calculateArea() {
        area = (base*height)/2;
        return area;
    }

    @Override
    public String toString() {
        return "Area of " +getColor() + " Triangle with height " + height + " and base " + base + " : " + calculateArea() ;
    }
}
