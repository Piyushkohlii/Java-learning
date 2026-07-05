public class vii_stringMethods{
    public static void main(String[] args){

        String name="Piyush";

        int length = name.length(); // tells length and size of the string

        char letter = name.charAt(0); // tells the characeter in the given index;

        int index = name.indexOf('i'); // tell the index of a character

        int lastIndex = name.lastIndexOf('i'); // tells the index of the last charcater index in case there are more than one

        String upperName = name.toUpperCase(); // changes to uppercase

        String lowerName = upperName.toLowerCase(); // changes to lowercase

        String name2 = "   piyush kohlii   ";

        name2 = name2.trim(); // it removes the whitespaces before the string and after the string

        name2 = name2.replace('h','s'); // to replace characters

        boolean isEmpty = name2.isEmpty(); // to check a string is empty or not

        // System.out.println(isEmpty);

        // if(name2.contains(" ")){
        //     System.out.println("your name contains a space");
        // }else{
        //     System.out.println("your name doesnot contain a space");
        // }

        // if(name.equals("piyush")){ // to sheck the string is equal to something or not
        //     System.out.println("name is already taken");
        // }else{
        //     System.out.println("name added");
        // }
         
        // to ignore the case sensitivity we can use name.equalsIgnoreCase("asd")

        // substring() = A method used to extract a portion of a string.substring(start,end) ehere end is excluded

        String email = "piyush123@gmail.com";

        // System.out.println("username : " + email.substring(0,9));
        // System.out.println("domain : "+email.substring(9,email.length())); // it we write only starting index then we dont have to specify the end if the end is the string end for real 

        System.out.println("username : " + email.substring(0,email.indexOf('@'))); // for all the different email cases
        System.out.println("domain : " + email.substring(email.indexOf('@')));


    }
}