import java.util.Scanner;
public class task4{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int rightAnswers = 0;
        do {
            int factor1 = (int) (Math.random() * 10) + 1;
            int factor2 = (int) (Math.random() * 10) + 1;
            System.out.print(factor1 + "x" + factor2 + "= ");
            int userAnswer = Integer.parseInt(scanner.nextLine()); 
            int rightAnswer = factor1 * factor2;
            if (userAnswer == rightAnswer){
                rightAnswers++;
                System.out.println("Correct! Amount of right answers: " + rightAnswers);
            } else {
                System.out.print("Not correct!");
                rightAnswers = 0;
            }

        } while( rightAnswers != 10);
        System.out.print("Congrats!!! You have 10 correct answers!");
    }
}
