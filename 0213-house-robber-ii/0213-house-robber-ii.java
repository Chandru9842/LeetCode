class Solution {
    private int solve(int[]dp,int i,int end,int[]nums){
        int prev2=nums[i];
        int prev1=Math.max(nums[i],nums[i+1]);
        int max=0;
        for(int j=i+2;j<end;j++){
            max=Math.max(nums[j]+prev2,prev1);
            prev2=prev1;
            prev1=max;
        }
        return prev1;
    }
   
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
        }
        int[]dp1=new int[n];
        int[]dp2=new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int first=solve(dp1,0,n-1,nums);
        int second=solve(dp2,1,n,nums);
        return Math.max(first,second);

        
    }
}