// Last updated: 12/28/2026, 3:11:40 PM
class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0) return "Green";
        else if(timer == 30) return "Orange";
        else if(timer > 30 && timer <= 90) return "Red";
        else return "Invalid";
    }
}