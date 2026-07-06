import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // enum = (enumerations) a special kind of class that
        //        represents a fixed set of constants
        //        the improve code readability and are easy to maintain
        //        more efficient with switches rather than comparing strings

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter a day of the week : ");
            String response = scanner.nextLine().toUpperCase();

            Day day = Day.valueOf(response);

            // System.out.println(day);
            // System.out.println(day.getDayNumber());
            switch (day) {
                case MONDAY, TUESDAY, WEDNESDAY, THRUSDAY, FRIDAY ->
                    System.out.println("it is a weekday");
                case SATURDAY, SUNDAY ->
                    System.out.println("it is the weekend");
            }
        } catch(IllegalArgumentException e){
            System.out.println("enter a valid day");
        }
    }
}
