package qspiderAssignments.Oops;

public class Car {
    Engine e = new Engine(100,10,"Petrol");
    int price;
    String model;
    Car(int price, String model){
        this.price = price;
        this.model = model;
    }
    void stop(){
        System.out.println("Car stopped");
    }
}
