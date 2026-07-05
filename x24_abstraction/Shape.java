public abstract class Shape{

    abstract double area(); //abstract method :  it must be implemented in all its child classes

    void display(){ // concrete method :  it can be inherited in all its child class
        System.out.println("thos os a shape");
    }
}