class Solution {
    public int rob(int[] nums) {
    
    //    int []dp=new int[nums.length+1];
    //    java.util.Arrays.fill(dp,-1);
    //    return robfrom(0,nums,dp);
    int n=nums.length;
    if(n==1){
        return nums[0];
    }
    if(n==2){
        return Math.max(nums[0],nums[1]);
    }
    int prev2=nums[0];
    int prev1=Math.max(nums[0],nums[1]);
    int max=Integer.MIN_VALUE;
    for(int i=2;i<n;i++){
        max=Math.max(nums[i]+prev2,prev1);
        prev2=prev1;
        prev1=max;

    }
    return max;

    
        
    }
    // public int robfrom(int i,int[] nums,int[]dp){
       
    //     if(nums.length<=i){
    //         return 0;
    //     }
    //      if(dp[i]!=-1){
    //         return dp[i];
    //     }
    //     int rob=nums[i]+robfrom(i+2,nums,dp);
    //     int skip=robfrom(i+1,nums,dp);
    //     dp[i]=Math.max(rob,skip);
    //     return dp[i];
    // }
}