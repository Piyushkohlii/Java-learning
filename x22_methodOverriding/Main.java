public class Main{
    public static void main(String[] args){

        // method overriding =  when a subclass provides its own
        //                      implementation of a method that is already defined
        //                       allows for code reusability and give specific implementations

        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move();
        cat.move();
        fish.move(); // since it print animal is running which is inappropriate because fish swims so we are gonna overide the move method in the fish class
        
    }

}