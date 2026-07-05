public class Fish implements Prey,Predator{

    @Override
    public void flee(){
        System.out.println("the fish is swimming away");
    } 

    @Override
    public void hunt(){
        System.out.println("this fish is hunting");
    }
}