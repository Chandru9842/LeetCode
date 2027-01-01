class Solution {
    int solve(int i,int j,String s1,String s2,int[][]dp){
        if(i>=s1.length()){
            // return j-1;
            return s2.length()-j;
            
        }
        if(j>=s2.length()){
            // return i-1;
            return s1.length()-i;

        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i)!=s2.charAt(j)){
            int insert=1+solve(i,j+1,s1,s2,dp);
            int delete=1+solve(i+1,j,s1,s2,dp);
            int replace=1+solve(i+1,j+1,s1,s2,dp);
            return dp[i][j]=Math.min(insert,Math.min(delete,replace));

        }
        else{
            return dp[i][j]=solve(i+1,j+1,s1,s2,dp);
        }
    }
    public int minDistance(String word1, String word2) {
        // int n=word1.length();
        // int m=word2.length();
        // int[][]dp=new int[n+1][m+1];
        // for(int i=0;i<=n;i++){
        //     dp[i][0]=i;
        // }
        //  for(int i=0;i<=m;i++){
        //     dp[0][i]=i;
        // }
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         if(word1.charAt(i-1)==word2.charAt(j-1)){
        //             dp[i][j]=dp[i-1][j-1];
        //         }
        //         else{
        //             dp[i][j]=1+Math.min(dp[i-1][j],Math.min(dp[i][j-1],dp[i-1][j-1]));
        //         }  
        //     }

        // }
        // return dp[n][m];

        // if(word2.length()>word1.length()){
        //     String temp=word1;
        //     word1=word2;
        //     word2=temp;
        // }
        int n=word1.length();
        int m=word2.length();
        int[]prev=new int[m+1];
        int[]curr=new int[m+1];
        for(int j=0;j<=m;j++){
            prev[j]=j;
        }
        for(int i=1;i<=n;i++){
            curr[0]=i;
            for(int j=1;j<=m;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    curr[j]=prev[j-1];
                }
                else{
                    int insert=1+curr[j-1];
                    int delete=1+prev[j];
                    int replace=1+prev[j-1];
                    curr[j]=Math.min(insert,Math.min(delete,replace));
                }

            }
            prev=curr;
            curr=new int[m+1];
        }
        return prev[m];



        
    }
}