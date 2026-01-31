package patternsInJava;
import java.util.*;
public class triangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows");
        int m = sc.nextInt();
        System.out.println("Enter number of columns");
        int n = sc.nextInt();
//        for (int i=1;i<=m;i++){
//            for (int j=1;j<=n;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        // Right angled Triangle
//        for (int i=1;i<=m;i++){
//            for (int j=1;j<=i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        // Hollow Rectangle
//        for (int i=1;i<=m;i++){
//            for (int j=1;j<=n;j++){
//                if(i==1 || j==1 || i==m || j==n){
//                    System.out.print(" * ");
//                } else {
//                    System.out.print("   ");
//                }
//            }
//            System.out.println();
//        }
        // Invert right angle triangle
//        for (int i=m;i>=1;i--){
//            for (int j=1;j<=i;j++){
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }
        // inverted right angle triangle rotated by 180
//        System.out.println("Enter length");
//        int k = sc.nextInt();
//        for (int i=1;i<=k;i++){
//            for (int j=1;j<=k-i;j++){
//                System.out.print("   ");
//            }
//            for (int j=1;j<=i;j++){
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }
        // floyd triangle
//        int a=1;
//        for (int i=1;i<=m;i++){
//            for (int j=1;j<=i;j++){
//                System.out.print(a++ +" ");
//            }
//            System.out.println();
//        }
        // 0, 1 Triangle
//        for (int i=1;i<=m;i++){
//            for (int j=1;j<=i;j++){
//                if((i+j)%2 == 0){
//                    System.out.print(1+" ");
//                } else {
//                    System.out.print(0+" ");
//                }
//            }
//            System.out.println();
//        }
        for (int i=1;i<=m;i++){
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for (int j=1;j<=2*(n-i);j++){
                System.out.print("  ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=m;i>=1;i--){
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for (int j=1;j<=2*(n-i);j++){
                System.out.print("  ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
