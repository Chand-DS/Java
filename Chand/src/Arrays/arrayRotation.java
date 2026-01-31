package Arrays;

public class arrayRotation {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7};
        int n = a.length;
        int temp = a[0];
        a[0] = a[n];
        a[n] = temp;
        for (int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }

    }
}
