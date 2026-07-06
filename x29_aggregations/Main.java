public class Main{

    public static void main(String[] args) {
        
        //aggregation : represents a "has-a" relationship between objects
        //              one object contains anpther object as part of its structure
        //              but the cpntained objects can exist independent


        Book book1 = new Book("the fellowship of the ring" , 423);
        Book book2 =  new Book("the two towers" , 352);
        Book book3 = new Book("the return of the king" , 414);

        Book[] books = {book1,book2,book3};

        // for( Book book : books ){
        //     System.out.println(book.displayInfo());
        // }

        Library library = new Library("nyc public library",1898 , books);

        library.displayInfo();
    }
}