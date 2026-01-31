package Arrays;

public class duplicacyInArray {
    public static void main(String[] args) {
        int a[] = {3,2,1,2,3};
        int n = a.length;
        //int[] b = new int[n];
        for (int i=0;i<n-1;i++){
           for(int j= i+1;j<n;j++){
               if (a[i]==a[j]){
                   System.out.print(a[j]+" ");
               }
           }
        }
    }
}
