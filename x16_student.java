public class x16_student{
    String name;
    int age;
    double gpa;
    boolean isEnrolled;

    x16_student(String name,int age,double gpa){
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    void study(){
        System.out.println(this.name + " is studying");
    }

    //it is a specialize method to initialize object
    //constructor is used to pass arguments to set values while creating object
}