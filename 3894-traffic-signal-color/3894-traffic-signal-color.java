class Solution {
    public String trafficSignal(int timer) {
        switch(timer){
            case 0:
            return "Green";
             case 30:
             return "Orange";
           
            //  return "Red";
             default:
             if(timer>30&&timer<=90){
                return "Red";
             }
             return "Invalid";
        }
        
    }
}