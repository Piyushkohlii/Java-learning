

public class Main{

    public static void main(String[] args) {
        // generics : a concept where you can write a class ,interface , or method
        //            that is compatible with different data ypes
        //            <T> type parameter (placeholder that gets replaced with a real type)
        //            <String> type argument (specifies the type)

        Box<String> box = new Box<>();
        box.setItem("Banana");
        System.out.println(box.getItem());

        // we can have more than one types

        Product<String , Double> product = new Product<>("apple" , 0.50);

        System.out.println(product.getItem());
        System.out.println(product.getPrice());




    }
}