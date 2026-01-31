package Arrays;
import java.util.*;
public class multiplicationOfMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows and cols of the matrix : ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] a = new int[rows][cols];
        int[][] b = new int[rows][cols];
        int[][] c = new int[rows][cols];
        System.out.println("Enter first matrix : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                b[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                for (int k=0;k<rows;k++){
                    sum = sum + a[i][k]*b[k][j];
                }
                c[i][j] = sum;
                sum = 0;
            }
        }
        System.out.println("Multiplication of matrix will be : ");
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
