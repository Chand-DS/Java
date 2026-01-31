package exercise;
import java.time.*;
import java.util.*;
public class swapWithoutTemp {
//    public static long palindrome(long n){
//        long temp = n;
//        long rev = 0;
//        if(n > -2147483648 && n < 2147483647) {
//            while (n != 0) {
//                long rem = n % 10;
//                rev = rev * 10 + rem;
//                n = n / 10;
//            }
//        } else {
//            return 0;
//        }
//
//        return rev;
//    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of an array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter values in array: ");
        for (int i=0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        for (int a: arr){
            System.out.print(a+" ");
        }
        System.out.println();
        int minIndex = arr[0];
        for(int i=1;i<=arr.length-1;i++){
            if(minIndex > arr[i]){
                minIndex = arr[i];
            }
        }
        System.out.println("Smallest element in an array: "+minIndex);
//        for(int i=0;i<num;i++){
//        System.out.print(fibo(i)+" ");
//    }
    }
    static int fibo(int a){
        if(a == 0){
            return 0;
        }
        if(a == 1){
            return 1;
        }
        return fibo(a-1) + fibo(a-2);
    }
    static int pow(int a, int b){
        if(b == 0){
            return 1;
        }
        return a*pow(a, b-1);
    }
}
