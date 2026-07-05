public class Main{

    public static void main(String[] args){
        //.toString() =  method inherited from the object class
        //               used to return a string representation of an object
        //               by default , it returns a has code as a unique identifier
        //               it can be overridden to provide meaning full details

        Car car1 =  new Car("Ford","Mustang" ,2025,"red");
        Car car2 = new Car("baleno","suzuki" , 2018,"blue");

        //after overriding the tostring method we can print the car object directly 
        System.out.println(car1); 
        System.out.println(car2); 

    }
}