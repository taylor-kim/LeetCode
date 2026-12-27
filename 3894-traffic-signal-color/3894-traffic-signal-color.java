class Solution {
    public String trafficSignal(int timer) {
        return mySol(timer);
    }

    public String mySol(int timer) {
        if (timer == 0) return "Green";
        if (timer == 30) return "Orange";
        if (30 < timer && timer <= 90) return "Red";

        return "Invalid";
    }
}