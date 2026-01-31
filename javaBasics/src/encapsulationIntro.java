public class encapsulationIntro {
    public static void main(String[] args){
        Child Prem = new Child();
        Prem.lifeStyle();
    }
}
class Parent{
    String  Profession="Business";
}
class Child extends Parent{
    String Profession = "Job";
    void lifeStyle(){
        System.out.println(super.Profession);
        System.out.println(Profession);
    }
}
