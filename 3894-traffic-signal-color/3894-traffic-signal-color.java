class Solution {
    public String trafficSignal(int timer) {
        for(int i = 0 ; i <= timer ; i++){
            if(timer == 0){
                return "Green";
            }else if(timer == 30){
                return "Orange";
            }
            else if(timer > 30 && timer <= 90){
                return "Red";
            }
        
        }
        return "Invalid";
    }
}