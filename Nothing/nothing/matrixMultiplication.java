import java.util.Scanner;
public class matrixMultiplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int a[][] = new int[row][col];
        int b[][] = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                a[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                b[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
        int c[][] = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                for (int k=0;k<row;k++){
                    c[i][j] += a[k][j]*b[i][k];
                }
            }
        }
        for (int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
