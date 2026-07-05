import java.util.Arrays; // to use all the array methods
import java.util.Scanner;

public class x12_arrays{
    public static void main(String[] args){
        // arrays : collection of datatypes in a variable

        String fruits[] = { "bananaa" , "apple", "pineapple"};

        fruits[2] = "mango"; // by this we can change the value of array in any index

        int numOfFruits = fruits.length; // to find the size of array

        // System.out.print(numOfFruits);

        // for(int i=0;i<numOfFruits;i++){
        //     System.out.print(fruits[i]+" ");
        // }

        // Arrays.sort(fruits); // it is used to sort array into ascending order

        // Arrays.fill(fruits, "pineapple"); // add a value in each index of array


        //enhanced for loop

        // for(String fruit : fruits){
        //     System.out.print(fruit+" ");
        // }

        // enterring user inputs into array

        Scanner scanner = new Scanner(System.in);

        // int[] arr = new int[5]; 

        // for(int i=0;i<5;i++){
        //     System.out.print("enter the elements : ");
        //     arr[i]=scanner.nextInt();
        // }

        // for(int i : arr){
        //     System.out.print(i+" ");
        // }

        // searching element in an array () (Linear Search)

        int[] arr2 = {12,3,4,2,34,5};

        int target = 2;

        for(int i=0;i<arr2.length;i++){
            if(arr2[i]==target){
                System.out.println("target is present in index no. :" + i);
            }
        }
    }
}