package oopsConcept;

public class polyMorphismExample {
    public static void main(String[] args){
//        stationary s1 = new stationary();
//        s1.books();
//        s1.books(120);
        currency c1 = new currency();
        c1.note();
        currency c2 = new coin();  // UpCasting
        c2.note();
    }
    public static class stationary{
        void books(){
            System.out.println("There are thousands of books in the shop");
        }
        void books(int x){ // Polymorphism
            System.out.println("There are "+x+" books of mathematics");
        } // method overloading
    }
    public static class currency{
        public void note(){
            System.out.println("100 Rs");
        }
    }
    public static class coin extends currency{
        public void note(){
            System.out.println("50 Paisa");
        }
    }
}
