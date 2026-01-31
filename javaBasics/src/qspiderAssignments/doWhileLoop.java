package qspiderAssignments;
import java.util.Scanner;
public class doWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        do {
            System.out.println("Enter Any Number ");
            int n = sc.nextInt();
            int temp = n;
            int fact = 1;
            while (n > 0) {
                fact = fact * n;
                n--;
            }
            System.out.println(temp+" ! = "+fact);
            System.out.println("Press 1 to find factorial of another number or press other to exit ");
            x = sc.nextInt();
        }while (x == 1);
    }
}
