public class DpTabulation {
    static int fibDpT(int n){
        int[] fib=new int[8];
        fib[0]=0;
        fib[1]=1;
        for(int i=2;i<=n;i++){
            fib[i]=fib[i-1]+fib[i-2];
        }
        return fib[n];
    }
    static int triDpT(int n){
        int[] tri=new int[8];
        tri[0]=0;
        tri[1]=1;
        tri[2]=1;
        for(int i=3;i<=n;i++){
            tri[i]=tri[i-1]+tri[i-2]+tri[i-3];
        }
        return tri[n];
    }
    public static void main(String[] args) {
        int ans=fibDpT(3);
        int res=triDpT(4);
        System.out.println(ans);
        System.out.println(res);
    }
}