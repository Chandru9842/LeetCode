class Solution {
    public int minPathSum(int[][] grid) {
        // int m=grid.length;
        // int n=grid[0].length;
        // int[][]dp=new int[m][n];
        // for(int[]row:dp){
        //     java.util.Arrays.fill(row,-1);
        // }
        // return solve(0,0,m,n,grid,dp);
    



    //Space optimization
    int m=grid.length;
    int n=grid[0].length;
    int[]dp=new int[n];
    dp[0]=grid[0][0];
    for(int i=1;i<n;i++){
        dp[i]=grid[0][i]+dp[i-1];
    }
    for(int i=1;i<m;i++){
        dp[0]+=grid[i][0];
        for(int j=1;j<n;j++){
            dp[j]=grid[i][j]+Math.min(dp[j],dp[j-1]);
        }
    }
return dp[n-1];

        
        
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