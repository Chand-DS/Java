package PracticeProgram;
import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp=num;
        int sum=0;
//        int digits = (int) Math.floor(Math.log10(num)+1);
        int digit=findDigit(num);
        while (num != 0){
            int rem = num%10;
            sum = sum+findPow(rem,digit);
            num /= 10;
        }
        if(temp == sum){
            System.out.println(temp+" is a armstrong number");
        } else {
            System.out.println(temp+" is not a armstrong number");
        }

    }
    public static int findDigit(int n){
        int digit=0;
        while (n != 0){
            int rem = n%10;
            digit++;
            n /= 10;
        }
        return digit;
    }
    public static int findPow(int a, int b){
        int pow=1;
        for (int i=1;i<=b;i++){
            pow = pow*a;
        }
        return pow;
    }
}
