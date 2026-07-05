public class x11_variableScope{

    static int x=3; // CLASS : it can be accesed in any method hence it is declared in the static region
    public static void main(String[] args){

        //variable scopes : where a variable can be accesed
         
        //local scope : in a method if a variable is defined then i will only be suitable till that method and there it will be known as local scope

        int x=1;  //LOCAL

        System.out.println(x);
    }

    static void doSomething(){
        int x=2;

    }
}