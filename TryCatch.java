import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {
        System.out.println("Test Score Average Calculator - Insert two numbers (0,00 to 10,00)");
        try{
            Scanner objFirstGrade = new Scanner(System.in);
            System.out.println("Insert the First Grade: ");
            Double firstGrade = objFirstGrade.nextDouble();

            Scanner objSecondGrade = new Scanner(System.in);
            System.out.println("Insert the Second Grade: ");
            Double secondGrade = objSecondGrade.nextDouble();

            Double mean = (firstGrade+secondGrade)/2;

            System.out.printf("Your average grade is: %.2f", mean);
            }
        catch (InputMismatchException e){
            System.out.println("You must insert a numerical input!");
        }
    }
}