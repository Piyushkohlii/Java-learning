public class vi_printf{
    public static void main(String[]  args){
        
        //printf it is used to format the output
        //%[flags][width][.precision][specifier-character]

        String name= "piyush";
        char firstLetter = 'p';
        int age=23;
        double height = 5.7;
        boolean isEmployee = true;

        // System.out.printf("Hello %s\n",name); //%s for string
        // System.out.printf("your name starts with %c\n",firstLetter); //% c for characters
        // System.out.printf("you are %d years old\n",age); //%d is for integer
        // System.out.printf("your height is %f inches\n",height); //%f for double values
        // System.out.printf("Employee : %b\n",isEmployee); //%b for booleans

        // System.out.printf("%s is %d year old",name,age); //we can combine them also

        // to format the decimal number upto desired decimal places;

        double price= 34.699549;

        // System.out.printf("%.2f\n",price); //.2 for two places // they roundof the number also
        // System.out.printf("%.3f\n",price); // .3 for three places , .n for n number of places

        int number= 345;

        // System.out.printf("%+d",number); // we can add sign too 

        int number2=14402020;

        // System.out.printf("%,d",number2); // we can seperate the number by comma also in each places
        int number3=-1234;
        
        // System.out.printf("% d\n",number2); //space for possitive numbers and nothin in case of negative numbers
        // System.out.printf("% d\n",number3);
        // System.out.printf("%(d",number3); //it outputs the negative number in ()

        int id1=1;
        int id2=12;
        int id3=123;
        int id4=1234;

        // System.out.printf("%04d\n",id1); //this is used to format the output in 4 digit where it will start  
        // System.out.printf("%04d\n",id2); // from 0
        // System.out.printf("%04d\n",id3);
        // System.out.printf("%04d\n",id4);

        // System.out.printf("%4d\n",id1); // here it will be just empty space in acse there is not any digit 
        // System.out.printf("%4d\n",id2); // before 4
        // System.out.printf("%4d\n",id3);
        // System.out.printf("%4d\n",id4);

        // System.out.printf("%-4d\n",id1); // by adding - it will left justify the pattern 
        // System.out.printf("%-4d\n",id2); 
        // System.out.printf("%-4d\n",id3);
        // System.out.printf("%-4d\n",id4);
        
    }
}