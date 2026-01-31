//linear search
import java.util.*;
public class Intro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        int a[] = new int[10];
//        System.out.println("Please enter the list :");
//        for(int i=1;i<5;i++){
//            a[i] = Integer.parseInt(sc.next());
//        }
//        System.out.println("Please enter the number you want to search :");
//        int key = sc.nextInt();
//
//        for (int j=0;j<a.length;j++){
//            if(a[j] == key){
//                System.out.println("the number you want to search is at index:"+j);
//                break;
//            }
//        }
        int n = sc.nextInt();
        int x = 1;
        while(n>0){
            x = x*n;
            n--;
        }
        System.out.println(x);
       // System.out.println("Invalid Key");
//        int[] arr = {1, 3, 5, 6, 9, 10};
//        int key = 2;
//        for (int i=0;i< arr.length;i++){
//            if(arr[i]==key){
//                System.out.println("the number you want to search is :"+arr[i]);
//                break;
//            }
//        }
//        System.out.println("invalid key");
    }
}
