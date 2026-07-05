public class x17_overloadedConstructor{
    
    public static void main(String[] args){
        
        x17_user user1 = new x17_user("piyush");
        x17_user user2 = new x17_user("aayush", "ayush@gmail.com");
        x17_user user3 = new x17_user("aayushhh", "ayushhh@gmail.com","23");

        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age); 

        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age); 

        System.out.println(user3.username);
        System.out.println(user3.email);
        System.out.println(user3.age);

    }
}