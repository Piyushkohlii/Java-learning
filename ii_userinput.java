import java.util.Scanner;

public class ii_userinput {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        // System.out.print("Enter your name: ");
        // String name = scanner.nextLine(); //nextline will read the whole line if we put only next it will read character untill a space , and it read only strings

        // System.out.print("Enter your age:");
        // int age = scanner.nextInt(); //nextint is for integer

        // System.out.print("Enter your gpa:");
        // double gpa = scanner.nextDouble(); //for the decimal numbers;

        // System.out.print("Are you a student:(true/false");
        // boolean isStudent = scanner.nextBoolean();


        // System.out.println("Your name is " + name);
        // System.out.println("and age is " + age);
        // System.out.println("your gpa is " + gpa);
        // if(isStudent){
        //    System.out.println("you are a student");
        // }else{
        //     System.out.println("not a student");
        // }

        // common issues while taking input 

        // System.out.print("enter your age :");
        // int age = scanner.nextInt(); //in this case the nextline method will reas the gap which is \n after the age int so it will not scan the string for color and output will be like your age is 34 your fav color is 
        // //to deal with it after scannin a integer we perform anextline method again after that;
        // scanner.nextLine();

        // System.out.print("enter your favourite color:");
        // String color =  scanner.nextLine();

        // System.out.println("your age is " + age);
        // System.out.println("your fav color is "+ color);

        // qs. calculate area of a rectangle

        double length=0;
        double breadth = 0;
        double area=0;

        System.out.print("enter the length:");
        length = scanner.nextDouble();

        System.out.print("enter the breadth:");
        breadth = scanner.nextDouble();

        area = length*breadth;
        System.out.print("area of the reactangle is : " + area + "cm²");

        scanner.close(); // it is mandatory to close the scanner at the end of the code 
    }
}