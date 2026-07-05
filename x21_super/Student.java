public class Student extends Person{

    double gpa;

    Student(String first,String last,double gpa){
        // this.first = first;
        // this.last =last; // we cannot assing the attributes of the parent class like this 
        // we have to use the super keyoword as
        super(first,last);
        this.gpa = gpa;
    }

    void showGpa(){
        System.out.println(this.first + "'s gpa is : "+ this.gpa);
    }
}