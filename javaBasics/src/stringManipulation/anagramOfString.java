package stringManipulation;
import java.util.Scanner;
public class anagramOfString {
    public static boolean isAnagram(String a, String b) {
        boolean isAnagram = false;
        boolean visit[] = new boolean[b.length()];
        if (a.length() == b.length()) {
            for (int i = 0; i < a.length(); i++) {
                char c = a.charAt(i);
                isAnagram = false;
                for (int j = 0; j < b.length(); j++) {
                    if (b.charAt(j) == c && !visit[j]) {
                        visit[j] = true;
                        isAnagram = true;
                        break;
                    }
                }
                if (!isAnagram){
                    break;
                }
            }
        }
        if (isAnagram) {
            return true;
        } else {
            return false;
        }
    }

    static boolean validAnagram(String s1, String s2){
        if(s1.length() != s2.length()) return false;

        int[] char_count = new int[26];

        for(int i=0;i<s1.length();i++){
            char_count[s1.charAt(i) - 'a']++;
            char_count[s1.charAt(i) - 'a']--;
        }
        for(int count:char_count){
            if(count != 0){ return false;}
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        System.out.println(isAnagram(a,b));
    }
}
