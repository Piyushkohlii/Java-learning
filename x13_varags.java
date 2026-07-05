public class x13_varags{
    public static void main(String[] args){
        // varags = allow  a method to accept a varying no. of arguments
        //          makes method more flexible, no need for overloaded methods
        //          java will pack the arguments into an array
        //          ...(ellipsis)

        System.out.println(add(1,23,4,5));
        System.out.println(avg(8,7.5,9,10));
    }

    static int add(int... numbers){
        int sum=0;
        for(int number : numbers){
            sum+=number;
        }
        return sum;
    }

    static double avg(double... numbers){
        int len = numbers.length;
        int sum=0;
        for(double num : numbers){
            sum+=num;
        }
        return sum/len;
    }
}