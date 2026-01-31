package searchingAndSorting;

public class bubbleSort {
    public static void main(String[] args){
        int a[] = {5,4,3,1,2};
//        int n = a.length-1;
//        bubble(a,n);
//        for(int i=0;i<n;i++){
//            System.out.print(a[i]+" ");
//        }
        // bubble sort
//        for (int i=0;i<a.length-1;i++){
//            for (int j=0;j<a.length-1-i;j++){
//                if (a[j]>a[j+1]){
//                    int temp = a[j];
//                    a[j]=a[j+1];
//                    a[j+1]=temp;
//                }
//            }
//        }
//        for (int i=0;i<a.length-1;i++){
//            System.out.print(a[i]+" ");
//        }
        // selection sort
        for (int i=0;i<a.length-1;i++){
            int smallElement=i;
            for (int j=i+1;i<a.length;i++){
                if (a[j]>smallElement){
                    smallElement=j;
                }
            }
            int temp=a[smallElement];
            a[smallElement]=a[i];
            a[i]=temp;
        }
    }
    static void bubble(int a[], int n){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(a[j+1]<a[j]){
                    swap(a,a[j+1],a[j]);
                }
            }
        }
    }

    static void swap(int arr[],int a,int b) {
        int temp =arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}
