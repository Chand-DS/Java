import java.util.Scanner;
public class Main {
//    public static int lastWordLength(String s){
//        String[] arr = s.split(" ");
//        int lastLength=0;
//        for (int i=arr.length-1;i>=0;i--){
//            lastLength = arr[i].length();
//            break;
//        }
//        return lastLength;
//    }
//    public static boolean validPalindrome(String str){
//        String s1 = "";
//        for (int i=0;i<str.length();i++){
//            if(str.charAt(i)>64 && str.charAt(i)<=122){
//                s1 = s1+str.charAt(i);
//            }
//        }
//        s1.toLowerCase();
//        String rev = "";
//        for (int i=0;i<s1.length();i++){
//            rev = s1.charAt(i)+rev;
//        }
//        if (rev.equals(s1)){
//            return true;
//        }else {
//            return false;
//        }
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        String str = sc.nextLine();
//        System.out.println(validPalindrome(str));
//        System.out.println(lastWordLength(str));
        System.out.println("Enter any factorial : ");
        int n = sc.nextInt();
        int num = 0;
        for (int i=5;i<=n;i=i*5){
            num = num + n/i;
        }
        System.out.println("Number of trailing zeros "+num);
    }
    }



