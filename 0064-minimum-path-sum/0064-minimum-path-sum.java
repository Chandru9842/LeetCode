class Solution {
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][]dp=new int[m][n];
        for(int[]row:dp){
            java.util.Arrays.fill(row,-1);
        }
        return solve(0,0,m,n,grid,dp);

        
        
    }
    public int solve(int i,int j,int m,int n,int[][]grid,int[][]dp){
        if(i>=m||j>=n){
            return Integer.MAX_VALUE;
        }
        if(i==m-1&&j==n-1){
            return grid[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right=solve(i,j+1,m,n,grid,dp);
        int down=solve(i+1,j,m,n,grid,dp);
        dp[i][j]=grid[i][j]+Math.min(down,right);
        return dp[i][j];
    }
}