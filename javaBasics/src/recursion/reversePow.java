package recursion;
import java.util.*;

import static java.lang.Integer.reverse;

public class reversePow {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = reverse1(a);
        System.out.println(b);
        System.out.println(revPow(a,b));

    }
    static int reverse1(int n){
        if(n<10){
            return n;
        }else {
            n = n%10;
            return reverse1(n/10);
        }
    }
    static int revPow(int a,int b){
        if(b==0){
            return 1;
        } else {
            return revPow(a,b-1)*a;
        }
    }
}
