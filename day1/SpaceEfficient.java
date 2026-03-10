public class SpaceEfficient {
    static int fib(int n){
        int prev2=0;
        int prev1=1;
        for(int i=2;i<=n;i++){
            int curr=prev2+prev1;
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
    static int tri(int n){
        int prev3=0;
        int prev2=1;
        int prev1=1;
        for(int i=3;i<=n;i++){
            int curr=prev3+prev2+prev1;
            prev3=prev2;
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
    public static void main(String[] args) {
        int a=fib(5);
        System.out.println(a);
        int b=tri(5);
        System.out.println(b);
    }
}
