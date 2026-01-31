package recursion;

public class FiboSeries {
    public static void main(String[] args){
        int a=0,b=1;
        System.out.print(a+" "+b+" ");
        fiboSeriesPrint(0,1,5);
    }
    public static void fiboSeriesPrint(int a,int b,int n){
        if(n==0){
            return;
        } else {
            int c=a+b;
            System.out.print(c+" ");
            fiboSeriesPrint(b,c,n-1);
        }
    }
}
