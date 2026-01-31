package com.company;

public class recursionProblem {
    public static void main(String[] args){
        //System.out.println(power(3,4));
//        int n=10;
//        for(int i=0;i<n;i++){
//            System.out.print(fibo(i)+" ");
            System.out.println(fact(5));
    }
//    public static int fibo(int n) {
//      if(n==0){
//          return 0;
//      }
//      if(n==1||n==2){
//          return 1;
//      } else {
//          return fibo(n-1)+fibo(n-2);
//      }
//    }
//    public static int power(int a, int b){
//        if (b==0){
//            return 1;
//        } else {
//            return power(a, b - 1)*a;
//        }
    public static int fact(int n){
        if(n==1){
            return 1;
        } else {
            return fact(n-1)*n;
        }
    }

}
