package recursion;
import java.util.*;
public class noOfWays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println(waysInMatrix(n,m));
    }
    static int waysInMatrix(int n,int m){
        if(n==1 || m==1){
            return 1;
        }else{
            return waysInMatrix(n-1,m)+waysInMatrix(n,m-1);
        }
    }
}
