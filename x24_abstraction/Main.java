public class Main{

    public static void main(String[] args){
        // abstract = Used to define abstract class and methods
        //            abstraction is the process of hiding implementation details
        //            and showing only the essential features
        //            abstract classes cant be instantiated directly
        //            can contain 'abstract' methods (which must be implemented)
        //            can contain 'concrete' methods ( which are inherited)

        // Shape shape = new Shape(); // we cant create object from shaoe class becuase it is an abstract class

        Circle circle =  new Circle(4);
        Triangle triangle = new Triangle(4,5);
        Rectangle rectangle = new Rectangle(7,8);

        circle.display();
        triangle.display();
        rectangle.display();

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());

    }
}