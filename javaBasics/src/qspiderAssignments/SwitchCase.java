package qspiderAssignments;
import java.util.Scanner;
public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Press 1 for finding the factorial of a number");
        System.out.println("Press 2 for finding the power of a number");
        System.out.println("Press 3 to check a number is prime number or not");
        int x = sc.nextInt();
        switch (x) {
            case 1 :
                int d;
                do {
                    System.out.println("Enter a number you want factorial of ");
                    int n = sc.nextInt();
                    int fact = 1;
                    for (int i = 1; i <= n; i++) {
                        fact = fact * i;
                    }
                    System.out.println(n + " ! = " + fact);
                    System.out.println("Press 1 to find factorial of other number or press other number to exit...");
                    d = sc.nextInt();
                }while (d==1);
                break;
            case 2 :
                int e;
                do {
                    System.out.println("Enter first number : ");
                    int a = sc.nextInt();
                    System.out.println("Enter second number : ");
                    int b = sc.nextInt();
                    int pow = 1;
                    for (int i = 1; i <= b; i++) {
                        pow = pow * a;
                    }
                    System.out.println(a + " raised to the power " + b + " is " + pow);
                    System.out.println("Press 1 to print power of another number or press other number to exit...");
                    e = sc.nextInt();
                }while (e==1);
                break;
            case 3 :
                int f;
                do {
                    System.out.println("Enter a number : ");
                    int p = sc.nextInt();
                    int count = 0;
                    for (int i = 1; i <= p; i++) {
                        if (p % i == 0) {
                            count++;
                        }
                    }
                    if (count == 2) {
                        System.out.println("It is a prime number");
                    } else {
                        System.out.println("It is not a prime number");
                    }
                    System.out.println("Press 1 to check prime number again for another number or press other number to exit...");
                    f = sc.nextInt();
                }while (f==1);
                break;
            default :
                System.out.println("Please enter any valid operator");
        }
    }
}
