package qspiderAssignments;
import java.util.Scanner;
public class progBatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();    // Question 133
//        String[] arr = name.split(" ");
//        for (int i=0;i<arr.length;i++){
//            String rev = new StringBuffer(arr[i]).reverse().toString();
//            System.out.print(rev+" ");
//        }
//        System.out.println("Enter any String :");
//        String x = sc.nextLine();
//        String rev = new StringBuffer(x).reverse().toString();
//        if(rev.equals(x)){
//            System.out.println("Strings are Palindrome");
//        } else {
//            System.out.println("Strings are not Palindrome");
//        }
//        for (int i=10;i<100;i++){
//            int n=i;
//            int temp=n;
//            int sum=0;
//            int prod=1;
//            while (n>0){
//                int r = n%10;
//                sum += r;
//                prod *= r;
//                n = n/10;
//            }
//            if (temp == sum+prod){
//                System.out.println(i+" is a special number");
//            }
//        }
        // Prime number from 1 to 50
//        for (int j = 0; j <= 50; j++) {
//            int count = 0;
//            int n = j;
//            int i = 1;
//            while (i <= n) {
//                if (n % i == 0) {
//                    count++;
//                }
//                i++;
//            }
//            if (count == 2) {
//                System.out.println(j+" Prime Number");
//            }
//        }
        System.out.println("Enter limit of fibonacci series ");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        int sum=0;
        int i=3;
        System.out.print(a+" "+b+" ");
        while (i<=n){
            sum = a+b;
            System.out.print(sum+" ");
            a = b;
            b = sum;
            i++;
        }
    }
}
