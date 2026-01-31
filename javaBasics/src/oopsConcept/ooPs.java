package oopsConcept;

public class ooPs {
    public static void main(String[] args){
//        laptop l1 = new laptop();  // creating an object
//        l1.productName = "Mac Book";
//        l1.numberOfProcessor=4;
//        System.out.println(l1.productName+" "+l1.numberOfProcessor);
//          encapsulationIntro en = new encapsulationIntro();
//          en.todayStocksPrice();

     //   l1.performance();
//
//        laptop l2 = new laptop("HP",4);
//
//        l2.productName = "Window";
//        l2.numberOfProcessor = 4;
//        System.out.println(l2.productName+" "+l2.numberOfProcessor);
//        l2.performance();
//        pc p1 = new pc("ASUS",4);
        /* Access Modifiers:-
           Public : Accessible to outside the class
           private : Accessible within the class only
           Protected : Accessible to child class only (Inheritance)
           */
        /*
        Method Overloading :- method with same name with different parameter.
        Method Overriding :- method which can be written in super and subclass with same name and same parameter
                             method overriding occur only in inheritance.
         */

    }
    public static class laptop{
        String productName; // state
         int numberOfProcessor;

        public laptop(String productName, int numberOfProcessor) { // Constructor
            this.productName = productName;
            this.numberOfProcessor = numberOfProcessor;
        }

        void performance(){
            System.out.println(productName+" Performance is insane"); // Behaviour
        }
    }
    //Inheritance
    class pc extends laptop{
        public pc (String productName,int numberOfProcessor){
            super(productName,numberOfProcessor);
        }


    }

}
