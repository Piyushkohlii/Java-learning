public class Main{
    public static void main(String[] args){
        
        // they help protect object data and add rules for accessinf or modifying them
        // getters = methods that make a dield readable
        // setters =  methods that make a field writeable

        Car car = new Car("CHarger","yellow" , 100000);

        // car.model = "corvette"; // we cant change the model of car like this untill we creae and use a set method

        car.setColor("black");
        car.setPrice(2000000);

        // System.out.println(car.color + " " + car.model + " " + car.price); 

        // now we will replace it with 

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());  //now the variables will get print even if they are set as private



    }
}