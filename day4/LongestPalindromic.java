
//Link:https://leetcode.com/problems/longest-palindromic-subsequence/description/
public class LongestPalindromic {
    public int longestPalindromeSubseq(String s) {
        String r=new StringBuilder(s).reverse().toString();
        int m=s.length();
        int n=r.length();
        int[][] dp=new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(s.charAt(i-1)==r.charAt(j-1))
                dp[i][j]=1+dp[i-1][j-1];
                else
                dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
            return dp[m][n];
        }
        public static void main(String[] args) {
            LongestPalindromic obj=new LongestPalindromic();
            int res=obj.longestPalindromeSubseq("bbab");
            System.out.println(res);
        }
}