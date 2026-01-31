package recursion;
import java.util.*;
public class powFunc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        int b = sc.nextInt();
       // System.out.println(power(a,b));
        double pow = 1.00;
        while(b != 0){
            pow = pow*a;
            b--;
        }
        System.out.println(pow);
    }
//    static int power(int a,int b){
//        if(b==0){
//            return 1;
//        }
//        else{
//            return power(a,b-1)*a;
//        }
//    }
}
