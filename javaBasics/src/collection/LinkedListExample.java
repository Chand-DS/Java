package collection;
import java.util.LinkedList;
import java.util.Stack;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(1, 4);
        System.out.println(l1);
        l1.remove(2);
        System.out.println(l1);

        Stack<Integer> s1 = new Stack<>();
        s1.add(2);
        s1.add(6);
        s1.add(8);
        System.out.println(s1.pop());
    }
}
