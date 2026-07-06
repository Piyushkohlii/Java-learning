import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        //Runtime polymorphism  = When the method that gets executed is decided
        //                        at runtime on the actual typeof the object
        
        Scanner scanner = new Scanner(System.in);

        Animal animal;

        System.out.println("would you like a dog or a cat?(1 for fog , 2 for cat : ");
        int choice = scanner.nextInt();

        if(choice ==1){
            animal = new Dog();
            animal.speak();
        }else if( choice == 2){
            animal = new Cat();
            animal.speak();
        }

}
}
