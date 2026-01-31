package PracticeProgram;

import java.util.Scanner;

public class fibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter range of fibonacci series : ");
//        int n = sc.nextInt();
//        int a = 0,b=1;
//        System.out.print(a+" ");
//        System.out.print(b+" ");
//        int i=1;
//        while (i<=n){
//            int c = a+b;
//            System.out.print(c+" ");
//            a = b;
//            b = c;
//            i++;
//        }
           // Binary Search
//        System.out.println("Enter the size of the array : ");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        System.out.println("Enter the sorted array : ");
//        for (int i=0;i<arr.length;i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println("Enter the number you want to search in the array : ");
//        int key = sc.nextInt();
//        int l=0,h=arr.length-1;
//        while (l<=h){
//            int mid = (l+h)/2;
//            if(key > arr[mid]){
//                l = mid+1;
//            } else if (key == arr[mid]) {
//                System.out.println(key+" is present in the array at the index "+mid);
//                break;
//            }
//            else if (key < arr[mid]){
//                h = mid-1;
//            } else {
//                System.out.println(key+" is not present in the array");
//            }
//        }
        //bubble sort
//        System.out.println("Enter the size of an array");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        System.out.println("Enter any array :");
//        for (int i=0;i<arr.length;i++){
//            arr[i] = sc.nextInt();
//        }
//        for (int i=0;i<arr.length-1;i++){
//            for (int j=0;j<arr.length-1;j++) {
//                if (arr[j + 1] < arr[j]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }
//        for (int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
        int arr[] = {10,20,30,40,5,50,60};
        for (int i=0;i<arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if (arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(arr[0]);
    }
//    public static boolean checkPalindrome(int num){
//        if(num<0){
//            return false;
//        }
//        if (num<10){
//            return true;
//        }
//        int digit = (int) Math.floor(Math.log10(num)-1);
//
//    }
}
