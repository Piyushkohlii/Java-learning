import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        
        // arrayList  : a resizable array that stores objects (autoboxing)
        //              arrays are fixed in size , but arraylists can change

        ArrayList<Integer> list = new ArrayList<>();

        list.add(3);
        list.add(2);
        list.add(1);

        // list.remove(0); // it will remove the element in the index 0
        // list.set(0,5); // it is used to update a element of a index
        // System.out.println(list.get(0)); // it is used toge the element of index 0;
        // System.out.println(list.size()); //it is used to get the size of arraylist

        Collections.sort(list); // it is used to sort the array

        // System.out.println(list);

        try(Scanner scanner = new Scanner(System.in)){

        ArrayList<String> foods =  new ArrayList<>();

        System.out.print("enter the number of food you would like : ");
        int num = scanner.nextInt();
        scanner.nextLine();

        for(int i=0;i<num;i++){
            System.out.println("Enter the food : ");
            String food = scanner.nextLine();
            foods.add(food);
        }

        System.out.println(foods);
    }
    }
}