package OOps;

public class OOPs {
    public void main(String[] args){
        laptop l1 = new laptop();
        l1.nameOfLaptop = "Dell";
        l1.numberOfProcessor=6;
        System.out.println(l1.nameOfLaptop+" "+l1.numberOfProcessor);

    }
    class laptop {
        String nameOfLaptop;
        int numberOfProcessor;
    }
}
