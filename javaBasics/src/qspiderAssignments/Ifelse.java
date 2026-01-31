package qspiderAssignments;
import java.lang.*;
import java.util.Scanner;
public class Ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter First Number : "); // biggest of 3
//        int x = sc.nextInt();
//        System.out.println("Enter Second Number : ");
//        int y = sc.nextInt();
//        System.out.println("Enter Third Number : ");
//        int z = sc.nextInt();
//        if(x>y && x>z){
//            System.out.println("The Biggest is : "+x);
//        } else if (y>x && y>z) {
//            System.out.println("The Biggest is : "+y);
//        } else {
//            System.out.println("The Biggest is : "+z);
//        }
//        System.out.println("Enter First Number : "); // biggest of 4
//        int a = sc.nextInt();
//        System.out.println("Enter Second Number : ");
//        int b = sc.nextInt();
//        System.out.println("Enter Third Number : ");
//        int c = sc.nextInt();
//        System.out.println("Enter Fourth Number : ");
//        int d = sc.nextInt();
//        if (a>b && a>c && a>d){
//            System.out.println("The Biggest is : "+a);
//        } else if (b>a && b>c && b>d) {
//            System.out.println("The Biggest is : "+b);
//        } else if (c>a && c>b && c>d) {
//            System.out.println("The Biggest is : "+c);
//        } else {
//            System.out.println("The Biggest is : "+d);
//        }
//        System.out.println("Enter any year : "); //leap year
//        int year = sc.nextInt();
//        if(year%4 == 0){
//            System.out.println(year+" is a leap year");
//        } else {
//            System.out.println(year+" is not a leap year");
//        }
//        System.out.println("Enter any character : "); // check whether character is alphabet or not
//        char c = sc.next().charAt(0);
//        if (c >= 'a' && c<= 'z' || c >= 'A' && c<= 'Z'){
//            System.out.println(c+" is a alphabet");
//        } else {
//            System.out.println(c+" is not a alphabet");
//        }
//        System.out.println("Enter any character : "); // check whether it is uppercase or lowercase alphabet
//        char c = sc.next().charAt(0);
//        if (c >= 'a' && c<= 'z'){
//            System.out.println(c+" is a lowercase alphabet");
//        } else if(c >= 'A' && c<= 'Z') {
//            System.out.println(c+" is an uppercase alphabet");
//        } else {
//            System.out.println(c+" is not an alphabet");
//        }
//        System.out.println("Enter any character : "); // check whether it is alphabet, digit or special character
//        char c = sc.next().charAt(0);
//        if(c >= 'a' && c<= 'z' || c >= 'A' && c<= 'Z'){
//            System.out.println(c+" is an alphabet");
//        } else if (c >= '0' && c<= '9'){
//            System.out.println(c+" is a digit");
//        } else {
//            System.out.println(c+" is a special character");
//        }
//        System.out.println("Enter first side of a triangle : "); // check whether triangle is valid or not
//        int x = sc.nextInt();
//        System.out.println("Enter second side of a triangle : ");
//        int y = sc.nextInt();
//        System.out.println("Enter third side of a triangle : ");
//        int z = sc.nextInt();
//        if(x+y>z && x+z>y && y+z>x){
//            System.out.println("It is a valid triangle");
//        } else {
//            System.out.println("It is not a valid triangle");
//        }
//        System.out.println("Enter first angle of a triangle : "); // to check triangle is valid or not if angles is given
//        int x = sc.nextInt();
//        System.out.println("Enter second angle of a triangle : ");
//        int y = sc.nextInt();
//        System.out.println("Enter third angle of a triangle : ");
//        int z = sc.nextInt();
//        if(x+y+z == 180){
//            System.out.println("It is a valid triangle");
//        } else {
//            System.out.println("It is not a valid triangle");
//        }
//        System.out.println("Enter first side of a triangle : "); // check whether a triangle is equilateral,isosceles or scalene
//        int x = sc.nextInt();
//        System.out.println("Enter second side of a triangle : ");
//        int y = sc.nextInt();
//        System.out.println("Enter third side of a triangle : ");
//        int z = sc.nextInt();
//        if (x == y && y == z && z == x){
//            System.out.println("This is an equilateral triangle");
//        } else if (x==y || y==z || z==x){
//            System.out.println("This is a isosceles triangle");
//        } else {
//            System.out.println("This is a scalene triangle");
//        }
//        double a = sc.nextDouble();  // roots of a quadratic equation
//        double b = sc.nextDouble();
//        double c = sc.nextDouble();
//        double root1,root2;
//        double determinant = b*b -4*a*c;
//        if(determinant>0){
//            root1= -b + Math.sqrt(determinant)/2*a;
//            root2 = b + Math.sqrt(determinant)/2*a;
//            System.out.println(root1+" "+root2);
//        } else if(determinant == 0){
//            root1 = root2 = -b/2*a;
//            System.out.println(root1);
//        } else{
//            double real = -b/2*a;
//            double imaginary = Math.sqrt(-determinant)/2*a;
//            System.out.println(real+" "+imaginary);
//        }
//        System.out.println("Enter costPrice : ");
//        int costPrice = sc.nextInt();
//        System.out.println("Enter sellingPrice : ");
//        int sellPrice = sc.nextInt();
//        if(costPrice == sellPrice){
//            System.out.println("No Profit No Loss");
//        } else if (costPrice>sellPrice){
//            int loss = costPrice - sellPrice;
//            float perLoss = loss*100/costPrice;
//            System.out.println("You're in loss of "+perLoss+" %");
//        } else {
//            int profit = sellPrice - costPrice;
//            float perPro = profit*100/costPrice;
//            System.out.println("You're in profit of "+perPro+" %");
//        }
//        System.out.println("enter any number : ");
//        int n = sc.nextInt();
//        int count=0;
//        int temp=0;
//        while(n>0){
//            temp = n%10;
//            n = n/10;
//            count++;
//            n--;
//        }
//        System.out.println(count);
    }
}
