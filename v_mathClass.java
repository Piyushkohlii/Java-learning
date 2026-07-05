public class v_mathClass{
    public static void main(String[] args){

        // System.out.println(Math.PI); // it will give you the value of pie
        // System.out.println(Math.E); // it will give you the value of exponent that is e

        double result;

        // result = Math.pow(2,5);//it will give the value of 2^5;
        // result = Math.abs(-10); // it will absolute value (where it will ignore the sign)
        // result =  Math.sqrt(9); // to find square root of a number
        // result = Math.round(3.648768); // exact number if it iw smaller than number.5 and one greater if it is larger than number.5)
        // result = Math.ceil(3.14); // if the number is in point then it will be its one larger number 
        // result = Math.floor(3.14); // it will remove the decimal number and just print 0 after the point
        // result = Math.max(10,20) ; // it will compare and tell which is maximum between these two
        // result =  Math.min(10,20); // it will compare and tell the smaller number out of these two

        // System.out.println(result);

        // to find hypotenuse

        double a=24;
        double b=45;
        double c=0;

        c=Math.sqrt(Math.pow(a,2)+Math.pow(b,2));

        // System.out.println(c);

        // to find the circumferance and area of a circle of radious r

        double r = 25;

        double circumferance = Math.round((2*(Math.PI)*r)*100.0)/100.0;

        System.out.println("circumferance : "+circumferance);
        
        double area = Math.round((Math.PI*Math.pow(r,2))*100.0)/100.0;

        System.out.println("area : " + area);

        
    }
}