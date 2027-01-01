/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int a=1;
        int ans=n;
        while(a<=ans){
            int mid = a + (ans - a) / 2;
            if(guess(mid)==0){
                return mid;
            }
            else if(guess(mid)==-1){
                ans=mid-1;

            }
            else{
                a=mid+1;
            }
        }
        return ans;
       
    }
}