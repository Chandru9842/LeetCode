class Solution {
    int solve(int i,int j,String s1,String s2,int[][]dp){
        if(i>=s1.length()||j>=s2.length()){
            return 0;
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return 1+solve(i+1,j+1,s1,s2,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        else{
            return dp[i][j]=Math.max(solve(i+1,j,s1,s2,dp),solve(i,j+1,s1,s2,dp));
        }
    }
    public int minDistance(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        int[][]dp=new int[m][n];
        if(word1.length()==1&&word2.length()==1){
            if(word1.charAt(0)==word2.charAt(0)){
            return 0;
            }
            else if(word1.charAt(0)!=word2.charAt(0)){
                return 2;

            }
        }
        for(int[]i:dp){
            java.util.Arrays.fill(i,-1);

        }
       
        int common=solve(0,0,word1,word2,dp);
        return (m+n)-(2*common);
        
    }
}