package oopsConcept;
class SmartPhone{ // class
    int ram;
    int price;
    static String model;
    public void review(){
        System.out.println("Good!");
    }
    public void review(String x){   //method overloading
        x="Iphone Review";
        System.out.println(x);
    }
}

class GrandFather{
    String bankBalance = "50 cr";
    String property = "80 beegha";
    void profession(){
        System.out.println("Businessman");
    }
}
class Father extends GrandFather{
    String property="50 beegha";
    void profession(){
        super.profession();
        System.out.println("Corporate Job");
        System.out.println(super.property);
    }
}
public class revision {
    public static void main(String[] args){
//        System.out.println(SmartPhone.model="Iphone 13");
//        SmartPhone s1 = new SmartPhone(); // object creation
//        s1.price=70000;
//        s1.ram=8;
//        s1.review();
//        System.out.println(s1.price+" "+s1.ram);
          Father f = new Father();
        System.out.println(f.bankBalance);
        f.profession();
    }
}
