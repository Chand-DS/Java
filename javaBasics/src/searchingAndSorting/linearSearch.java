package searchingAndSorting;
import java.util.*;
public class linearSearch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n= sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements of the array: ");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the number you want to search: ");
        int key = sc.nextInt();
        for(int i=0;i<a.length;i++){
            if(a[i] == key){
                System.out.println(key+" present at index of "+i);
            }
        }
    }
}
