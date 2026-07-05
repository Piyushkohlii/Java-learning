public class x19_static {

    public static void main(String[] args) {
        
        // static = makes a variable or method belong to the class
        //          rather than to any specific object.
        //          commonly used for utility methods or shared resources

        x19_friend friend1 = new x19_friend("aarush");
        x19_friend friend2 = new x19_friend("yogesh");
        x19_friend friend3 = new x19_friend("yash");

        // System.out.println(friend1.numOfFriends);
        // System.out.println(friend3.numOfFriends);
        // // since the datatype of numoffreinds is just int so it is not increasing with the number of objects we have to use static keywords in tha variable

        // System.out.println(friend1.numOfFriends);
        // System.out.println(friend3.numOfFriends);

        //we can simply use the class name instead of calling object specifically

        // System.out.println(x19_friend.numOfFriends);

        x19_friend.showFriends();

    }
}