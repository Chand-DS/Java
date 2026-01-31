package searchingAndSorting;
import java.util.Scanner;
public class twoSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        int n = sc.nextInt();
        int[] num1 = new int[n];
        for (int i=0;i<n;i++){
            num1[i] = sc.nextInt();
        }
        int[] num2 = new int[n];
        for (int i=0;i<n;i++){
            num2[i] = sc.nextInt();
        }
        int[] num3 = new int[n];
        for (int i=0;i<n;i++){
            num3[i] = num1[i]+num2[i];
        }
        for (int i=0;i<n;i++){
            System.out.print(num3[i]+" ");
        }

    }
}
