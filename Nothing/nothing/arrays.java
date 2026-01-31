import java.util.*;
public class arrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int n = sc.nextInt();
        System.out.println("Enter columns :");
        int m = sc.nextInt();
        int a[][] = new int[n][m];
        int b[][] = new int[n][m];
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] = sc.nextInt();
            }
        }
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                b[i][j] = sc.nextInt();
            }
        }
        int c[][] = new int[n][m];
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                c[i][j] = a[i][j]+b[i][j]; // Matrix Addition
            }
        }
        for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
//        int a[] = new int[5];
//        System.out.print("Enter numbers :");
//        for (int i = 0;i<5;i++){
//            a[i] = sc.nextInt();
//        }
//        System.out.println("Resulted Array :");
//        for (int i=0;i<5;i++){
//            System.out.print(a[i]+" ");
//        }

    }
}
