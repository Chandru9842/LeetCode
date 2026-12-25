class Solution {
    public int func(int i,int j ,int[][]dp,int m,int n){
        if(i>=m||j>=n){
            return 0;

        }
        if(i==m-1&&j==n-1){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        dp[i][j]=
        func(i,j+1 ,dp,m,n)+
        func(i+1,j ,dp,m,n);

        return dp[i][j];
        // if()
    }
    public int uniquePaths(int m, int n) {
        // int[][]dp=new int[m][n];
        // for(int i=0;i<m;i++){
        // dp[i][0]=1;
        // }
        // for(int j=0;j<n;j++){
        //     dp[0][j]=1;
        // }
        // // dp[1][0]=1;
        // for(int i=1;i<m;i++){
        //     for(int j=1;j<n;j++){
        //         dp[i][j]=dp[i-1][j]+dp[i][j-1];
        //     }
        // }
        // return dp[m-1][n-1];
        int[][]dp=new int[m][n];
         for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        func(0,0,dp,m,n);
        if(m==1&&n==1){
            return 1;
        }
       

        return dp[0][0];
    }
}