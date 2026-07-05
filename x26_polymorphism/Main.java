public class Main{

    public static void main(String[] args){

        //polymorphism : "poly" = "many"
        //               "morph" = "shape"
        //               objects can identify as other objects
        //               objects can be treated as objects of a common superclass

        // it can be achievd using interfaces too

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat =  new Boat();

        // car.go();
        // bike.go();
        // boat.go();

        // Car[] cars = {car,bike,boat}; // we cant assing the bike and boat in the cars because they are from different classes

        Vehicle[]  vehicles = {car,bike,boat};
        
        for(Vehicle vehicle : vehicles){
            vehicle.go();
        }

    }
}