class Solution {
    int solve(int i,int j,int cnt,String text1,String text2,int[][]dp){
        if(i>=text1.length()||j>=text2.length()){
            return 0;
        }
        if(text1.charAt(i)==text2.charAt(j)){
            dp[i][j]=cnt+solve(i+1,j+1,cnt,text1,text2,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        else{
            dp[i][j]=Math.max(solve(i+1,j,cnt,text1,text2,dp),solve(i,j+1,cnt,text1,text2,dp));
            return dp[i][j];
            }

    }
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][]dp=new int[m][n];
        for(int i[]:dp){
            java.util.Arrays.fill(i,-1);
        }
        return solve(0,0,1,text1,text2,dp);
        
    }
}