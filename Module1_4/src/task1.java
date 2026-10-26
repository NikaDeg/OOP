import java.util.Scanner;
public class task1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] firstNames = {"Jussi","Nea","Mark","Veera","Kevin"};
        String[] lastNames = {"Green","Doe", "Bush", "Brown", "Mehiläinen"};
        System.out.println("How many random names ? ");
        int rounds = scanner.nextInt();
        for (int i = 0; i < rounds; i++ ) {
            int index1 = (int) (Math.random() * 5);
            int index2 = (int) (Math.random() * 5);
            String newName = (firstNames[index1] + " " + lastNames[index2]);
            System.out.println("New name: " + newName);
        }
    }
}
