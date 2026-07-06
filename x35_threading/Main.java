
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // threading  : allows a program ti run multiple tasks simultaneously
        //              helps improve performance with time-consuming opeartions
        //              (File I/O ,network communication , or any background tasks)
        // how to create a thread
        // option 1: extend the thread class (simpler)
        // option 2 : implement the runnable interface (better)
        
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("You have 5 seconds to enter your name : ");

            MyRunnable myRunnable = new MyRunnable();

            Thread thread = new Thread(myRunnable);

            thread.setDaemon(true);

            thread.start();

            System.out.println("Enter yout name : ");
            String name = scanner.nextLine();
            System.out.println("Hello " + name);

        }
    }

}
