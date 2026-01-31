package stringManipulation;
import java.util.Scanner;
public class reverseString {
    public static void reverseString(char[] s){
        System.out.print("[");
        for(int i=s.length-1;i>=0;i--){
            System.out.print(s[i]+",");
        }
        System.out.print("]");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] arr = new char[n];
        for (int i=0;i<n;i++){
            arr[i] = sc.next().charAt(i);
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
//        String s = sc.nextLine();
//        char[] a = s.toCharArray();
//        reverseString(a);
//        System.out.println("Enter any String : ");
//        String name = sc.nextLine();
//        String rev = "";
//        for(int i=0;i<name.length();i++){
//            rev = name.charAt(i)+rev;
//        }
//        System.out.println(rev);
//        if (name.equals(rev)){
//            System.out.println("String is palindrome");
//        } else {
//            System.out.println("String is not palindrome");
//        }
    }
}
