package qspiderAssignments.Oops;

public class CarDriverClass {
    public static void main(String[] args) {
        Car Audi = new Car(4500000,"A4");
        System.out.println(Audi.price+" "+Audi.model+" "+Audi.e.type);
        Audi.e.start();
        ElectricCar e1 = new ElectricCar();
        e1.start();
        Vehicle v1 = new ElectricCar(); //upcasting
        v1.start();
        ElectricCar e2 = (ElectricCar) v1;
        e2.start();

    }
}
