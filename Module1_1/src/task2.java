public class task2 {

    public static void main(String[] args) {
        String star = "*";
        String space = " ";
        int numberOfSpaces = 3;

        for (int numberOfStars = 1; numberOfStars <= 7; numberOfStars += 2) {
            System.out.println(space.repeat(numberOfSpaces) + star.repeat(numberOfStars));
            numberOfSpaces--;
        }
    }
    }

