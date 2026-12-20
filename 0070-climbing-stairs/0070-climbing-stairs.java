class Solution {
    public int ans(int[]dp,int n){
        if(dp[n]!=-1){
            return dp[n];
        }
        if(n<=3){
            dp[n]=n;
            return n;
        }
        else{
            dp[n]=ans(dp,n-1)+ans(dp,n-2);
            return dp[n];
        }
    }
    public int climbStairs(int n) {
        // if(n==1){
        //     return 1;
        // }
        // int[]dp=new int[n];
        // dp[0]=1;
        // dp[1]=2;
        // for(int i=2;i<n;i++){         //Bottom to up apporach
        //     dp[i]=dp[i-1]+dp[i-2];
        // }
        // return dp[n-1];


        // now the top to down approach
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
        int ans1=ans(dp,n);
        return dp[n];

        
    }
}