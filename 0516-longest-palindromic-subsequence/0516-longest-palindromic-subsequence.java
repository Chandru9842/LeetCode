class Solution {
    int solve(int cnt,int i,int j,String s,int[][]dp){
        if(i>j){
            return 0; 
        }
        if(i==j){
            return 1;
        }
        if(s.charAt(i)==s.charAt(j)){
            return cnt+solve(cnt,i+1,j-1,s,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        dp[i][j] =Math.max(solve(cnt,i+1,j,s,dp),solve(cnt,i,j-1,s,dp));
        return dp[i][j];
    }
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int[][]dp=new int[n][n];
        for(int i[]:dp){
            java.util.Arrays.fill(i,-1);
        }
        // int n=s.length();
        return solve(2,0,n-1,s,dp);
        
    }
}