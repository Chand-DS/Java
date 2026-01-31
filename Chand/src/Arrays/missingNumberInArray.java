package Arrays;
import java.util.*;
public class missingNumberInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int n1 = arr.length+1;
        int sum = (n1*(n1+1))/2;
        for (int i=0;i<arr.length;i++){
            sum = sum-arr[i];
        }
        System.out.println("Missing number is : "+sum);
    }
}
