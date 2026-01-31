package arrays;
import java.util.Scanner;
import java.util.*;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr1[] = {10, 8, 16, 4, 7};
//        secondLargest(arr);
        System.out.println("Old array");
        for (int num : arr1) {
            System.out.print(num + " ");
        }
        System.out.println();
        reverseArray(arr1);
        System.out.println(" New array");
        for(int num: arr1){
            System.out.print(num+" ");
        }
    }
    static void reverseArray(int[] arr){
        int left =0;
        int right = arr.length-1;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
//        static void moveZeroToEnd(int[] arr){
//           int nonZeroIndex = 0;
//            for(int i=0; i<arr.length;i++){
//                if(arr[i] != 0){
//                    arr[nonZeroIndex] = arr[i];
//                    nonZeroIndex++;
//                }
//            }
//            while (nonZeroIndex < arr.length){
//                arr[nonZeroIndex] = 0;
//                nonZeroIndex++;
//            }
//        }
//        static int secondLargest(int[] arr){
//            int secondMax = -1;
//            int max = arr[0];
//            for (int i=1;i<arr.length;i++){
//              if(arr[i]>max){
//                  secondMax = max;
//                  max = arr[i];
//              } else if (arr[i]>secondMax && arr[i] != max) {
//                  secondMax = arr[i];
//              }
//            }
//            return secondMax;
//        }
    }