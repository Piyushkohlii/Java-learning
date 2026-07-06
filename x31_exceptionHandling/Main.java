import java.util.InputMismatchException;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        // exception : an event interrupts the normal flow of a program
        //             (dividing by zero, file not found, mismatch input type)
        //             surrounding any dangerous code iwth a try{} block
        //             try{} , catch{} , finally{}

        // System.out.println(1/0); // so it will give as an error because 0 cannot divide 1 so we will wrap it arounf try catch block to handle error so it wont interrupt our code


        // Scanner scanner =  new Scanner(System.in); // we can write this in the try parameter to avoid writinf scanner close

        try(Scanner scanner =  new Scanner(System.in)) {
            System.out.print("Enter a number : ");
            int number = scanner.nextInt();
            System.out.println(number);
        } catch (InputMismatchException e) {
            System.out.println("that wasnt a number");
        }
        //  finally {
        //     scanner.close(); // this always execute
        // }
        // } catch (Exception e){
        //     System.out.println("something went wrong");
        // }
        
        // try {
        //     System.out.println(1/0);
        // } catch (ArithmeticException e) {
        //     System.out.println("you cannot divide any number with zero , you dumbasss!!");
        // }

    }
}