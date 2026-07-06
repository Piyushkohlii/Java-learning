public class Car{

    //byt using the private access modifier we cant use these variables outisde of this class not teven in this inherited class
    private final String model; // we have use final to ensure that this variable cant be change because it dont have any set method
    private String color;
    private int price;

    Car(String model,String color,int price){
        this.model = model;
        this.color= color;
        this.price= price;
    }

    String getModel(){
        return this.model;
    }
    String getColor(){
        return this.color;
    }
    int getPrice(){
        return this.price;
    }

    void setColor(String color){
        this.color = color;
    }

    void setPrice(int price){
        this.price = price;
    }

}