import java.util.Arrays;

public class DpMemoisation {
    static int[] fibdp=new int[8];
    static int[] tridp=new int[9];
    static int fibDpM(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        if(fibdp[n]!=-1)
            return fibdp[n];
        fibdp[n]=fibDpM(n-1)+fibDpM(n-2);
        return fibdp[n];
    }
    static int triDpM(int n){
        if(n==0)
            return 0;
        if(n==1 || n==2)
            return 1;
        if(tridp[n]!=-1)
            return tridp[n];
        tridp[n]=triDpM(n-1)+triDpM(n-2)+triDpM(n-3);
        return tridp[n];
    }
    public static void main(String[] args) {
        Arrays.fill(fibdp,-1);
        Arrays.fill(tridp,-1);
        int ans=fibDpM(5);
        int res=triDpM(5);
        System.out.println(ans);
        System.out.println(res);
    }
}