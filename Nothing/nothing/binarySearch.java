import java.util.Scanner;
public class binarySearch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of array :");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter a array :");
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Enter number you want to search :");
        int key = sc.nextInt();
        int low = 0;
        int high = a.length-1;
        int mid = (low + high)/2;
        for(int i=low;i<=high;i++){
           if(a[mid]<key){
               low = mid+1;
           } else if (a[mid]>key) {
               high = mid-1;
           } else if (a[mid] == key) {
               System.out.println(a[mid]);
           }
       }
        
    }
}
