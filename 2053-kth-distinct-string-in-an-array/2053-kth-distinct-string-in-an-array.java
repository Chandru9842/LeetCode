class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer>map=new LinkedHashMap<>();
        for(String i:arr){
            // map.put(i,map.getOrDefault(i,0)+1);
            if(!map.containsKey(i)){
                // continue;
                map.put(i,1);
            }
            else{
                 map.put(i,map.getOrDefault(i,0)+1);
            }
        }
        for(String i:map.keySet()){
            if(map.get(i)==1){
                k--;
                if(k==0){
                    return i;
                }
            }
        }
        return "";
    }
}