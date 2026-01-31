package collection;
import java.util.*;
public class StackExample {
    public static void main(String[] args){
        Stack<String> st = new Stack<>();
        st.push("Chand");
        st.push("Babu");
        st.push("Java");
        System.out.println(st);
        System.out.println(st.pop());

    }
}
