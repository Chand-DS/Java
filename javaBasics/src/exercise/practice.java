package exercise;
import java.util.ArrayList;
import java.util.Scanner;
public class practice{
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter Number: ");
                int n = sc.nextInt();
                int temp = n;
                int revNum = 0;
                int sum = 0;
                int count = 0;
                while(n>0){
                        int rem = n % 10;
                        sum += rem;
                        count++;
                        revNum = revNum*10+rem;
                        n  /= 10;
                }
                System.out.println(revNum);
                System.out.println("sum of numbers in "+temp+ " is "+sum);
                System.out.println("count of numbers in "+temp+" is "+count);
                if(temp == revNum){
                        System.out.println(temp+" is palindrome number");
                } else {
                        System.out.println(temp+" is not a palindrome number");
                }
//                System.out.println("Enter a String: ");
//                String str = sc.next();
//                System.out.println("Original String: "+str);
//                StringBuilder s1 = new StringBuilder();
//                char[] ch = str.toCharArray();
//                for(int i= ch.length-1; i>=0;i--){
//                       s1.append(ch[i]);
//                }
//                System.out.println("Reversed String: "+s1);

//                System.out.println("Enter Start range: ");  // prime number in a range
//                int n1 = sc.nextInt();
//                System.out.println("Enter End Range: ");
//                int n2 = sc.nextInt();
//                ArrayList<Integer> primeNumbers = new ArrayList<>();
//                for(int i = n1; i <= n2; i++){
//                int count = 0;
//                for(int k=1;k<=i;k++){
//                        if(i % k == 0){
//                                count++;
//                        }
//                }
//                if (count == 2){
//                        primeNumbers.add(i);
//                }}
//                System.out.println("Prime Numbers between "+n1+" to "+n2+" will be: ");
//                for(int a:primeNumbers){
//                        System.out.print(a+" ");
//                }

//                System.out.println("Enter Character: ");
//                char n = sc.next().charAt(0);
//                if(String.valueOf(n).matches("[aeiouAEIOU]")){
//                        System.out.println(n+" is an Vowel");
//                } else {
//                        System.out.println(n+" is a Consonant");
//                }

//                for(int i=1;i<=10;i++){   // table from 1 to 30
//                        for(int j=1;j<=30;j++) {
//                                System.out.print(i * j + "  ");
//                        }
//                        System.out.println();
//                }
//                int[] arr = new int[10];  // sum of even number in array
//                int sum = 0;
//                for(int i=0;i<10;i++) {
//                        arr[i] = sc.nextInt();
//                        if (arr[i] % 2 == 0) {
//                                sum = sum + arr[i];
//                        }
//                }
//                System.out.println(sum);

//                String name = sc.nextLine();  //remove all consonant from string
//                String strNew = name.replaceAll("([^aeiouAEIOU])","");
//                System.out.println(strNew);
//                String s1 = "Chand";
//                String s2 =  new String("Chand");
//                System.out.println(s1 == s2);
//
//                System.out.println("java".lastIndexOf('a'));

        }
//        public String insertString(String originalString, String subString, int index){
//                String newString = "";
//                for(int i=0;i<originalString.length();i++){
//                        newString += originalString.charAt(i);
//                       if(i == index){
//                               newString += subString;
//                       }
//                }
//                return newString;
//        }
}
