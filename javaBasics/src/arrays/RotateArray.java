package arrays;

public class RotateArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 5, 4};
        for(int num: a){
            System.out.print(num+" ");
        }
        System.out.println();
        nextPermutation(a);
//        rotate(a, 3);
//        for (int num: a){
//            System.out.print(num+" ");
//        }
    }

    static void rotate(int[] arr, int k){
        k = k%arr.length;
        if(k<0){
            k = k+arr.length;
        }
        reverse(arr, 0, k-1);
        reverse(arr, k, arr.length-1);
        reverse(arr, 0, arr.length-1);
    }

    static void reverse(int[] arr, int a, int b){
        while(a<b){
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;

            a++;
            b--;
        }
    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void nextPermutation(int[] arr){
            int i = arr.length-2;
            while(i>0 && arr[i] >= arr[i+1]){
                i--;
            }
            if(i>=0){
                int j = arr.length-1;
                while(arr[i]>=arr[j]){
                    j--;
                }
                swap(arr,i,j);
            }
            reverse(arr, i+1, arr.length-1);

    }
}
