package exercise;

import java.util.ArrayList;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Start Range: ");
        int num = sc.nextInt();
        System.out.println("Enter End Range: ");
        int num1 = sc.nextInt();
        ArrayList<Integer> isArmstrongNumber = new ArrayList<>();
        for(int i=num;i<num1;i++){
            int count = ArmstrongNumber.numCount(i);
            int sum = 0;
            int k = i;
            while(k > 0){
                int temp = k % 10;
                sum = sum + ArmstrongNumber.pow(temp, count);
                k /= 10;
            }
            if (i == sum){
                isArmstrongNumber.add(i);
            }
        }
        System.out.println("Armstrong Number between "+num+" and "+num1+" will be: ");
        for (int a: isArmstrongNumber){
            System.out.print(a+" ");
        }
    }
    static int numCount(int n){
        int count = 0;
        while(n != 0){
            count++;
            n /= 10;
        }
        return count;
    }
    static int pow(int n, int m){
        int power = 1;
        for(int i=1;i<=m;i++){
            power = power*n;
        }
        return power;
    }
}
