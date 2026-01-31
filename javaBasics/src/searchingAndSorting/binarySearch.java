package searchingAndSorting;
import java.util.*;
public class binarySearch {
    public static void main(String[] args){
        int a[] = {1,2,3,4,5,6};
        int key =3;
        int high=a.length-1;
        binarySearch(a,0,high,key);
    }
    static int binarySearch(int a[],int l,int h,int key){
        l=0;
        h = a.length-1;
        while(l<=h){
            int mid = (l+h)/2;
            if(a[mid]==key){
                System.out.println(mid);
                break;
            }else if(a[mid]<key){
                l = mid+1;
            }else{
                h=mid-1;
            }
        }
        return -1;
    }
    // for infinite array
    static int infiniteSearch(int arr[],int l,int h,int key){
        l=0;
        h=1;
        while(l<=h){
            if(arr[h]<key){
                l=h;
                h=2*h;
            }else{
                return binarySearch(arr,l,h,key);
            }
        }
        return -1;
    }
}
