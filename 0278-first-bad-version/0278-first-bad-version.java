/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // for(int i=1;i<=n;i++){
        //     if(isBadVersion(i)){
        //         return i;
        //     }
        // }
        // return n;
        int a=1;
        int ans=n;
        while(a<ans){
            // int mid=(a+ans)/2;
            int mid = a + (ans - a) / 2;
            if(isBadVersion(mid)){
                ans=mid;

            }
            else{
                a=mid+1;
            }
        }
        return ans;
        
    }
}