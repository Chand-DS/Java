package collection;
import java.util.*;
public class Deque {
    public static void main(String[] args){
        ArrayDeque<Integer> adq = new ArrayDeque<>();
        adq.add(20);
        adq.add(25);
        adq.addFirst(15);
        adq.add(30);
        adq.addLast(35);
        System.out.println(adq);
        System.out.println(adq.peekFirst());
        System.out.println(adq.peekLast());
    }
}
