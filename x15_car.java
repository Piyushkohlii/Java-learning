public class x15_car{
    String make = "Ford";
    String model = "Mustang";
    int year =  2025;
    double price  = 5899029.92;
    boolean isRunning = true;

    void start(){
        isRunning=true;
        System.out.println("the engine has started");
    }

    void stop(){
        isRunning = false;
        System.out.println("the engine is stopped");
    }

    void drive(){
        System.out.println(model + " car is being driven ");
    }

    void brake(){
        System.out.println("brake is applied in " + model);
    }
}