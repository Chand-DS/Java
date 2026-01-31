package PracticeProgram;

public class Apple implements x,y{

    @Override
    public void makeMoney() {
        System.out.println("Do Job");
    }

    @Override
    public void makeMuscle() {
        System.out.println("Do Gym");
    }

    public static void main(String[] args) {
        Apple a1 = new Apple();

    }
}
