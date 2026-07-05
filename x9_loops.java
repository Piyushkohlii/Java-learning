import java.util.Scanner;

public class x9_loops{
    public static void main(String[] args){
        //while loops : repeat some code forever while some conditions remains true

        Scanner scanner = new Scanner(System.in);

        String name="";

        // while(name.isEmpty()){
        //     System.out.print("Enter your name : ");
        //     name = scanner.nextLine();
        // } // this will be put in a infinite loop untill the name is not empty

        // System.out.print("hello "+name);

        int age=0;

        // System.out.println("Enter your age: ");
        // age = scanner.nextInt();

        // while(age<=0){
        //     System.out.println("enter a valid age!");
        //     System.out.println("Enter your age: ");
        //     age = scanner.nextInt();
        // }

        // System.out.println("your age is "+age);

        // now doing the same thing in do while loop;

        // do while : it is used to do the task before checking the condition and then checking the condition

        // do{
        //     System.out.println("Enter your age : ");
        //     age = scanner.nextInt();
        // } while(age<=0);

        // System.out.println("your age is "+age);

        // for loop : execute some code a certain amount of time until it reaches the condition to stop

        // for(int i=0;i<=10;i++){
        //     System.out.println(i);
        // }

        // break and continue

        // break : weak out od the loop and stop the loop
        // continue : skip current iteration of a loop (SKIP)

        // for(int i=0;i<10;i++){
        //     if(i==5){
        //         continue;
        //     }
        //     if(i==7){
        //         break;
        //     }
        //     System.out.print(i);
        // }

        // nested loop = a loop inside another loop;
        
        // for(int i=0;i<3;i++){
        //     for(int j=0;j<3;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // program to print row and collumn by taking all input by user

        int row;
        int coll;
        char ch;

        System.out.print("enter no. of rows : ");
        row=scanner.nextInt();
        System.out.print("enter no. of collumn : ");
        coll =  scanner.nextInt();
        System.out.print("enter the character you want to print : ");
        ch = scanner.next().charAt(0);

        for(int i=0;i<row;i++){
            for(int j=0;j<coll;j++){
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
}