public class main {

    public static void main(String[] args) {
        
        //inheritance  = one class inherits the attribute and methods from another class 

        dog dog =  new dog();
        cat cat = new cat();

        // System.out.println(dog.isAlive);
        // System.out.println(cat.isAlive);

        // cat.eat();
        // dog.eat();

        dog.speak();
        cat.speak();

        System.out.println("is dog alive : "+ dog.isAlive);

        plant plant = new plant();

        plant.photosynthesis();
    }
}