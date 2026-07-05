public class x19_friend {

    static int numOfFriends=0;
    String name;


    x19_friend(String name){
        this.name=name;
        numOfFriends++;
    }

    static void showFriends(){
        System.out.println("you have "+ numOfFriends + " total number of freinds");
    }
}