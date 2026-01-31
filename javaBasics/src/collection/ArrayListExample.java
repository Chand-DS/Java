package collection;
import java.util.*;
public class ArrayListExample {
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i=20;i<220;i=i+20){
            arr.add(i);
        }

        System.out.println(arr);
        ArrayList<Integer> arr1 = new ArrayList<>();
        for(int nums: arr){
            if(nums > 99 && nums < 1000){
                arr1.add(nums);
            }
        }

        System.out.println(arr1);
    }
}