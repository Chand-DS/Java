public class oops {
    public static void main(String[] args) {
        // creation of object
         house h1 = new house();
         h1.furniture = 10;
         h1.name = "Shanti Niwas";
         System.out.println(h1.furniture+" "+h1.name);
         h1.balcony();
         h1.balcony(5);
    }
    // creation of class
    static class house{
        int furniture;
        String name;
        //creation of function/method
        void balcony(){
            System.out.println("There are 1 balcony in "+name);
        }
        void balcony(int n){
            System.out.println("There are "+n+" balcony in "+name);
        }
    }
}
