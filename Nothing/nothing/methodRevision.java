public class methodRevision {
    public static void main(String[] args){
        int c = maxOfTwo(3,4);

        System.out.println(c);
    }
    static int maxOfTwo(int a, int b){
        if(a>b){
            return a;
        } else {
            return b;
        }
    }
}
