package patternsInJava;

public class Pyramids {
    public static void main(String[] args) {
        // Print Diamond
        for (int i=1;i<=5;i++){
            for (int j=5;j>i;j--){
                System.out.print("  ");
            }
            for (int j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // Inverted Pyramid
        for (int i=5;i>=1;i--){


            for (int j=5;j>i;j--){
                System.out.print("  ");
            }
            for (int j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        // print star space star
//        for (int i=1;i<=5;i++){
//            for (int k=1;k<=i;k++){
//                System.out.print("* ");
//            }
//            for (int j=1;j<=1;j++){
//                System.out.print("  ");
//            }
//            for (int k=1;k<=i;k++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        // Pascal's Triangle
//        for (int i=0;i<5;i++){
//            for (int j=5;j>i;j--){
//                System.out.print(" ");
//            }
//            int number = 1;
//            for (int j=0;j<=i;j++){
//                System.out.print(number+" ");
//                number=number*(i-j)/(j+1);
//            }
//            System.out.println();
//        }
    }
}
