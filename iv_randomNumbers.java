import java.util.Random;

public class iv_randomNumbers {
    public static void main(String[] args){

        Random random = new Random();

        int number;

        number = random.nextInt(); //it will generate random number between -2 billion and +2 billion
        number = random.nextInt(1,7) // it will generate random number from 1 to 6 7 will ne excluded

        // System.out.println(number);

        double doublle;

        doublle = random.nextDouble(); //it will create number between 0 and 1 in decimals

        // System.out.println(doublle);

        boolean isHead;

        isHead = random.nextBoolean(); // randomly give true and false

        // System.out.println(isHead);



        
    }
}