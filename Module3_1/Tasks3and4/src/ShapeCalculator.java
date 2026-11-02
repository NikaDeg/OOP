import java.util.ArrayList;

public class ShapeCalculator {
    public static void main(String[] args){
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(4, "blue"));
        shapes.add(new Rectangle(2,3, "yellow"));
        shapes.add(new Triangle(5,2, "red"));

        for (Shape sh : shapes){
            System.out.println(sh);
        }


    }
}
