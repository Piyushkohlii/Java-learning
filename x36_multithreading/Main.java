public class Main{

    public static void main(String[] args) {
        
        // multithreading  : enables a program to run multiple threads concurrently
        //                   ( thread =  a set of instruction that run independently)
        //                   useful for background tasks or time-consuming operations

        // how to create a multi thread
        // option 1: extend the thread class (simpler)
        // option 2 : implement the runnable interface (better)

        MyRunnable myRunnable1 = new MyRunnable("Ping");
        MyRunnable myRunnable2 = new MyRunnable("Pong");

        Thread thread1 = new Thread(myRunnable1);

        Thread thread2 =  new Thread(myRunnable2);

        System.out.println("game start !");

        thread1.start();
        thread2.start();
        
        try{
            thread1.join();
            thread2.join();
        } catch ( InterruptedException e){
            System.out.println("main thread was interupted");
        }

        System.out.println("game over !");

    }
}