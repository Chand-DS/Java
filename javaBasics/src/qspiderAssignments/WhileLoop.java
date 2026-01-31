package qspiderAssignments;
import java.util.Scanner;
public class WhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int i=1;  // Even number between 1 to 100 and count of them
//        int count=0;
//        while(i<=100){
//            if(i%2==0){
//                System.out.print(i+" ");
//                count++;
//            }
//            i++;
//        }
//        System.out.println();
//        System.out.println("Even Number between 1 to 100 will be "+count);

//        int i=1; // divide by 7 and also end with 7 upto 300
//        int count=0;
//        while(i<=300){
//            if(i%7==0 && i%10==7){
//                System.out.print(i+" ");
//                count++;
//            }
//            i++;
//        }
//        System.out.println();
//        System.out.println("Number divisible by 7 and also end with 7 between 1 to 100 will be "+count);

//        int n = sc.nextInt(); // find the factor of a number and count of factor
//        int i=1;
//        int count=0;
//        while(i<n){
//            if(n%i==0){
//                System.out.println("Factors of "+n+" will be "+i+" ");
//                count++;
//            }
//            i++;
//        }
//        System.out.println("Total number of factors is "+count);

//        System.out.println("Enter any number : "); // Prime Number
//        int n=sc.nextInt();
//        int i=1,count=0;
//        while(i<=n){
//            if(n%i==0){
//                count++;
//            }
//            i++;
//        }
//        if(count==2){
//            System.out.println(n+" is a prime number");
//        } else {
//            System.out.println(n+" is not a prime number");
//        }

//        System.out.println("Enter the limit : "); // count prime up to 100
//        int n = sc.nextInt();
//        for (int i=1;i<=n;i++){
//            int count = 0;
//            for (int j=1;j<=i;j++){
//                if(i%j == 0){
//                    count++;
//                }
//            }
//            if (count == 2){
//                System.out.print(i+" ");
//            }
//        }

//        System.out.println("Enter any number : "); // Factorial of a number
//        int n = sc.nextInt();
//        int i=n,fact=1;
//        while(i>0){
//            fact=fact*i;
//            i--;
//        }
//        System.out.println("Factorial of "+n+" is "+fact);

//        System.out.println("Enter first number :"); // a raised to the power b
//        int a = sc.nextInt();
//        System.out.println("Enter second number :");
//        int b = sc.nextInt();
//        int i=1,pow=1;
//        while(i<=b){
//            pow=pow*a;
//            i++;
//        }
//        System.out.println(a+" raised to the power "+b+" is "+pow);
//        System.out.println("Enter any number : ");  // count the digits of a number
//        int n = sc.nextInt();
//        int count=0;
//        while(n != 0){
//            n=n/10;
//            count++;
//        }
//        System.out.println(count);
//        System.out.println("Enter any number: "); // reverse of a number and check palindrome
//        int n = sc.nextInt();
//        int rev=0;
//        int num = n;
//        int temp=0;
//        while(n > 0){
//            temp = n%10;
//            rev = rev*10 + temp;
//            n = n/10;
//        }
//        System.out.println("Reverse is "+rev);
//        if(num == rev){
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }
//        int i=1;     // factorial of 1 to 10
//        while (i<11){
//            int j=i,fact=1;
//            while(j>0){
//            fact=fact*j;
//            j--;
//            }
//            System.out.println("Factorial of "+i+" is "+fact);
//            i++;
//        }
        System.out.println("Enter any number : ");
        int n = sc.nextInt();
        int i = 1;
        int sum=0;
        while (i<n){
            if(n%i==0){
                System.out.print(i+" ");
                sum = sum+i;
            }
            i++;
        }
        System.out.println(" and sum is "+sum);
        if(n == sum){
            System.out.println("Perfect Number");
        }else {
            System.out.println("Not Perfect");
        }
    }
}
