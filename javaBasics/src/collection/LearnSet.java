package collection;
import java.util.*;
public class LearnSet {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Sets");
        set.add("Java");
        set.add("Tutorial");
    //    System.out.println(set);
        set.add("Java");
        set.add("Sets");
        System.out.println("Set 2 "+set);
        System.out.println(set.isEmpty());
    }
}
