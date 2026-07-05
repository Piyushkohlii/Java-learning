public class x10_methods{
    public static void main(String[] args){
        
        // methods : a block of reusable code that is executed when called method()
        
        String name = "Piyush";

        // happyBirthday(name); // argument : variable which is passed to the method to get that variables value

        int num1 = 8;
        int num2=9;

        // System.out.println(square(8,9));

        //overload methods : methods that share the same name but different parameters signature = name + parameter

        // int a=8;
        // int b=5;

        // System.out.println(add(8,5));

        // System.out.println(add(8,5,6)); // ,ethod can have same name if the arguments and parameter are different

        //varags : this is a methof that allows verying of arguments make methods more flexible and ther is no need for the overload methods
        // we use ...(ellipsis) which fits the arguments in an array
    }

    static void happyBirthday(String name){//parameter : to read the argument passed while calling the method
            System.out.println("Happy birthday to you");
            System.out.println("Happy birthday to you");
            System.out.println("may god bless you");
            System.out.println("may god bless you");
            System.out.println("Happy birthday dear "+name);
            System.out.println("Happy birthday to you");
    }

    static double square(int num1 , int num2){
        return num1*num2;
    }

    static double add( int a, int b){
        return a+b;
    }

    static double add( int a, int b,int c){
        return a+b+c;
    }

}