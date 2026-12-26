class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        // if(obstacleGrid[0][0]==1){
        //     return 0;
        // }
        // int m=obstacleGrid.length;
        // int n=obstacleGrid[0].length;
        // int[][]dp=new int[m][n];
        // dp[0][0]=1;
        // for(int i=1;i<n;i++){
        //     if(obstacleGrid[0][i]==0){
        //     dp[0][i]=dp[0][i-1];
        // }
        // else{
        //     dp[0][i]=0;
        // }
        // }
        // //for the rows
        // for(int j=1;j<m;j++){
        //     if(obstacleGrid[j][0]==0){
        //         dp[j][0]=dp[j-1][0];
        //     }
        //     else{
        //         dp[j][0]=0;
        //     }
        // }
        // for(int i=1;i<m;i++){
        //     for(int j=1;j<n;j++){
        //         if(obstacleGrid[i][j]==0){
        //             dp[i][j]=dp[i-1][j]+dp[i][j-1];
        //         }else{
        //             dp[i][j]=0;
        //         }

        //     }
        // }
        // return dp[m-1][n-1];

        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        int[][]dp=new int[m][n];
        if(obstacleGrid[0][0]==1||obstacleGrid[m-1][n-1]==1){
            return 0;
        }
        for(int[]row:dp){
            java.util.Arrays.fill(row,-1);
        }
        return solve(0,0,dp,m,n,obstacleGrid);
       
    }
        private int solve(int i,int j,int[][]dp,int m,int n,int[][]obstacleGrid){
            if(i>=m||j>=n){
                return 0;
            }
            if(i==m-1&&j==n-1){
                return 1;
            }
            if(obstacleGrid[i][j]==1){
                return 0;
            }
            if(dp[i][j]!=-1){
                return dp[i][j];
            }
            dp[i][j]=solve(i+1,j,dp,m,n,obstacleGrid)+solve(i,j+1,dp,m,n,obstacleGrid);
            return dp[i][j];

        }
}