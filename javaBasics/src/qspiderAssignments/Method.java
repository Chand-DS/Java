package qspiderAssignments;
import java.util.Scanner;
public class Method {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number to check whether the number is Strong number or not :");
        int n = sc.nextInt();
        if(findSum(n) == n){
            System.out.println(n+" is a Strong Number");
        } else {
            System.out.println(n+" is not a Strong Number");
        }
       // System.out.println("Factorial from till 15 : ");
       // for(int i=0;i<=15;i++){
      //      findFactorial(i);
    //  }
//        for (int i=0;i<=100;i++){
//            findPrimeNumber(i);
//        }
    }
    //find factorial
//    public static void findFactorial(int n){
//        int fact = 1;
//        for (int i=1;i<=n;i++){
//            fact=fact*i;
//        }
//        System.out.println(n+" != "+fact);
//    }
    // find prime number
//    public static void findPrimeNumber(int n){
//        int count=0;
//        for (int i=1;i<=n;i++){
//            if(n%i==0){
//                count++;
//            }
//        }
//        if (count == 2){
//            System.out.println(n+" is a prime number");
//        }
//    }
    public static int findSum(int n){
        int sum = 0;
        while (n>0){
            int rem = n%10;
            sum=sum+findFact(rem);
            n=n/10;
        }
        return sum;
    }
    public static int findFact(int n){
        int fact =1;
        for (int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
}
