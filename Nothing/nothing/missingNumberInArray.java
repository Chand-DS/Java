public class missingNumberInArray {
    public static void main(String[] args){
        int n = 5;
        int a[] = {1,2,3,5};
        int sum = n*(n+1)/2;
        for(int i=0;i<n-1;i++){
           sum -= a[i];
        }

        System.out.println(sum);
    }
}
