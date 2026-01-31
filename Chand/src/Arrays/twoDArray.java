package Arrays;
import java.util.*;
// matrix addition problem
public class twoDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns of the matrix : ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] a = new int[rows][cols];
        int[][] b = new int[rows][cols];
        int[][] c = new int[rows][cols];
        System.out.println("Enter your first matrix : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                 a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter your second matrix : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                b[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Addition of matrix is : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
               System.out.println(c[i][j]+" ");
            }
        }
    }
}
