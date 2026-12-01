class Solution {
    public static int reverse(int i){
        int rev=0;
        while(i>0){
            int digit=i%10;
            rev=rev*10+digit;;
            i/=10;
        }
        return rev;
    }

    public int findMirrorException(int[] nums) {
        // HashMap<Integer,Integer>map=new HashMap<>();
        HashSet<Integer>set=new HashSet<>();
        for(int i:nums){
            // map.put(i,map.getOrDefault(i,0)+1);
            set.add(i);
        }
        for(int i:set){
            int rev=reverse(i);
            if(!set.contains(rev)){
                return i;
            }
            else{
                continue;
            }
        }
        return -1;
        
    }
}