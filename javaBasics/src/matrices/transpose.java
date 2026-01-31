package matrices;
import java.util.Scanner;
public class transpose {
    public static void transPose(int[][] arr, int m, int n){
        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows");
        int m = sc.nextInt();
        System.out.println("Enter number of columns");
        int n = sc.nextInt();
//        int a[][] = new int[m][n];
//        int b[][] = new int[m][n];
//        int c[][] = new int[m][n];
//        System.out.println("Enter first matrix : ");
//        for (int i=0;i<m;i++){
//            for (int j=0;j<n;j++){
//                a[i][j] = sc.nextInt();
//            }
//        }
//        System.out.println("Enter second matrix : ");
//        for (int i=0;i<m;i++){
//            for (int j=0;j<n;j++){
//                b[i][j] = sc.nextInt();
//            }
//        }
//        for (int i=0;i<m;i++){
//            for (int j=0;j<n;j++){
//                c[i][j] = a[i][j] + b[i][j];
//            }
//        }
//        System.out.println("Addition will be : ");
//        for (int i=0;i<m;i++){
//            for (int j=0;j<n;j++){
//                System.out.print(c[i][j]+" ");
//            }
//            System.out.println();
//        }
        int arr[][] = new int[m][n];
        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        transPose(arr,m,n);
//        for (int i=0;i<m;i++){
//            for (int j=0;j<n;j++){
//                System.out.print(arr[j][i]+" ");
//            }
//            System.out.println();
//        }
    }
}
