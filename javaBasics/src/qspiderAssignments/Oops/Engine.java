package qspiderAssignments.Oops;

public class Engine {
    int hp;
    int strokes;
    String type;
    Engine(int hp,int strokes,String type){
        this.hp = hp;
        this.strokes = strokes;
        this.type = type;
    }
    void start(){
        System.out.println("Engine is starting");
    }
}
