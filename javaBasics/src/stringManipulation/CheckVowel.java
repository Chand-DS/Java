package stringManipulation;
import java.util.Scanner;
public class CheckVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character : ");
        char ch = sc.next().charAt(0);
        if (Character.isDigit(ch)){
            System.out.println(ch+" is a number");
        } else if (Character.isLetter(ch)) {
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                System.out.println(ch+" is a vowel");
            }else {
                System.out.println(ch+" is a consonant");
            }
        }
        else {
            System.out.println(ch+" is a special character");
        }
    }
}
