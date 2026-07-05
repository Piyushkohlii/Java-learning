import java.util.Scanner;

public class viii_ternaryOperators_switches{
    public static void main(String[] args){

        // ternary operators : (conditions) ? ifTrue : ifFalse 

        int score = 60 ;

        String result = (score>30) ? "pass" : "fail";

        // System.out.println(result);

        // enhanced switches :  a replacement for if else statemetns in case there are so many conditions

        Scanner scanner = new Scanner(System.in);
        String day= "";

        // System.out.print("Enter the day: ");
        day = scanner.nextLine();

        // switch(day){
        //     case "Monday" -> System.out.println("chest and back");
        //     case "Tuesday" -> System.out.println("shoulders and arms");
        //     case "Wednesday" -> System.out.println("legs and traps");
        //     case "Thrusday" -> System.out.println("chest and back");
        //     case "friday" -> System.out.println("shoulder and arms");
        //     case "Saturday" -> System.out.println("legs and traps");
        //     case "Sunday" -> System.out.println("rest day");
        //     default -> System.out.println( day + " is not a day");
        // }

        //or 

        // switch(day){
        //     case "Monday", "Thrusday" -> System.out.println("chest and back");
        //     case "Tuesday", "friday" -> System.out.println("shoulders and arms");
        //     case "Wednesday" ,"Saturday" -> System.out.println("legs and traps");
        //     case "Sunday" -> System.out.println("rest day");
        //     default -> System.out.println( day + " is not a day");
        // }

        // calculator program 

        int num1;
        int num2;
        char opt;

        System.out.print("enter number 1 : ");
        num1 = scanner.nextInt();
        System.out.print("enter the operand : ");
        opt = scanner.next().charAt(0);
        System.out.print("enter number 2 : ");
        num2 = scanner.nextInt();

        switch(opt){
            case '+' -> System.out.printf("%d + %d = %d\n", num1,num2,(num1+num2));
            case '-' -> System.out.printf("%d - %d = %d\n",num1 , num2,(num1-num2));
            case '/' -> System.out.printf("%d / %d = %d\n" , num1,num2,(num1 / num2));
            case 'x' -> System.out.printf("%d x %d = %d\n",num1,num2,(num1*num2));
        }
    }
}