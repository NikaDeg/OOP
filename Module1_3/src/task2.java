import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);
       System.out.print("Enter binary number: ");
       String binaryNumber = scanner.nextLine();
       int decimalNumber = 0;
       int j = 0;
       for (int i = binaryNumber.length()-1; i >=0; i-- ){
           if ( binaryNumber.charAt(i) == '1'){
               decimalNumber += (int)Math.pow(2, j);
           }
           j++;
        }
       System.out.print("Converted to decimal: " + decimalNumber);

    }
}
