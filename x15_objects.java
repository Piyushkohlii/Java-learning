
import java.util.Random;
import java.util.Scanner;

public class x15_objects{
    public static void main(String[] args){
        // Object : an entity that holds data(attribute)
        //          and can perform actions(methods)
        //          it is a reference data types 

        @SuppressWarnings("unused")
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        x15_car car = new x15_car();

        // car.isRunning = false; // we have change its attribute

        // System.out.println(car.model);
        // System.out.println(car.make);
        // System.out.println(car.year);
        // System.out.println(car.price);
        // System.out.println(car.isRunning);

        // System.out.println(car.isRunning);
        // car.start();
        // System.out.println(car.isRunning);
        // car.stop();
        // System.out.println(car.isRunning);

        car.drive();
        car.brake();
    }
}