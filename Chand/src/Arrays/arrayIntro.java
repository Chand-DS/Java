package Arrays;

import java.util.*;
public class arrayIntro {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number of students : ");
       int n = sc.nextInt();
       int marks[] = new int[n];
       System.out.println("Enter the marks of students : ");
       for (int i=0;i<n;i++){
           marks[i] = sc.nextInt();
       }
//        for (int i=0;i<n;i++){
//            System.out.print(marks[i]+" ");
//        }
       int avgMarks=0;
       for (int i=0;i<n;i++){
           avgMarks = avgMarks+marks[i];
       }
       int avg = (avgMarks)/n;
       System.out.println("Avarage is "+avg);
    }
}
