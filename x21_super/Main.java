public class Main{
    public static void main(String[] args){

        // super = refers to the parent class (subclass <- superclass)
        //         used in constructors and method overriding
        //         calls the parent constructor to initalise attributes

        Person person = new Person("Tom" , "Riddle");
        Student student  =  new Student("harry","potter",9.8);

        person.showname();
        // System.out.println(student.gpa);
        student.showGpa();
    }
}