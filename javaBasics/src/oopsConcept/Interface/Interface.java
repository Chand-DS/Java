package oopsConcept.Interface;
interface Man{
    void walk();
}
interface Women{
    void eat();
}
public class Interface implements Man,Women{
    @Override
    public void walk() {
        System.out.println("Man is walking");
    }

    @Override
    public void eat() {
        System.out.println("Women is eating");
    }

    public static void main(String[] args) {
        Interface I1 = new Interface();
        I1.eat();
        I1.walk();
    }
}


