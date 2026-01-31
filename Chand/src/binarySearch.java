import java.util.Scanner;
public class binarySearch {
    public static void main(String[] args){
        binarySearch bs = new binarySearch();
        int[] a = {2,4,9,10,15,18,20,26};
       // int key = 5;
        int x = bs.binarysearch(a,4);
        if(x == -1){
            System.out.println("Invalid Input");
        } else {
            System.out.println("The number found at index "+x);
        }

//        Scanner sc = new Scanner(System.in);
//        int arr[] = new int[10];
//        System.out.println("Enter the size of the array :");
//        int n = sc.nextInt();
//        System.out.println("Enter the elements of array :");
//        for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println("Enter the number you want to search :");
//        int key = sc.nextInt();
//        int first = 0,last = arr.length - 1;
//        while(first <= last){
//            int mid = (first + last)/2;
//            if(key == arr[mid]){
//                System.out.println("The number you want to search is present at "+mid);
//            } else if (key < arr[mid]){
//                last = mid - 1;
//            } else if(key > arr[mid]){
//                first = mid + 1;
//            } else {
//                System.out.println("You enter the wrong key");
//            }
//        }
    }
    int binarysearch(int[] a, int key) {
        int low = 0, high = a.length-1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == key) {
                return mid;
            }
            else if(a[mid] < key){
                high = mid-1;
            }
            else if(a[mid] > key){
                low = mid + 1;
            }
        }
        return -1;
    }
}
