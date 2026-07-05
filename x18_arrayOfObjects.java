public class x18_arrayOfObjects {
    public static void main(String[] args) {
        
        x18_car car1 = new x18_car("mustang" , "red");
        x18_car car2 = new x18_car("corvette" , "black");
        x18_car car3= new x18_car("charger" , "yellow");

        x18_car[] cars = {car1,car2,car3};

        // for(int i=0;i<cars.length;i++){
        //     cars[i].drive();
        // }

        for(x18_car car : cars){
            car.drive();
        }
    }
}