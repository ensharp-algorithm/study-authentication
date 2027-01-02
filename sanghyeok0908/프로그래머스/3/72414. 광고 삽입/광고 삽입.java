import java.util.*;

class Solution {

    public String solution(String play_time, String adv_time, String[] logs) {
        int n = 99 * 60 * 60 + 59 * 60 + 60;
        int[] times = new int[n];
        int playTime = changeInteger(play_time);
        int advTime = changeInteger(adv_time);
        
        for (int i = 0; i < logs.length; i++) {
            String[] split = logs[i].split("-");
            int start = changeInteger(split[0]);
            int end = changeInteger(split[1]);
            
            for (int j = start; j < end; j++) {
                times[j]++;    
            }
        }
        
        int advStart = 0, advEnd = advTime;
        long value = 0;
        
        for (int i = 0; i < advTime; i++) {
            value += times[i];
        }
        
        int maxStart = 0;
        long max = value;
        
        while(advEnd < playTime) {
            value -= times[advStart++];
            value += times[advEnd++];
            
            if (max < value) {
                maxStart = advStart;
                max = value;
            }
        }
        
        return changeString(maxStart);
    }
    
    int changeInteger(String time) {
        String[] split = time.split(":");
        return Integer.parseInt(split[0]) * 60 * 60 + Integer.parseInt(split[1]) * 60
            + Integer.parseInt(split[2]);
    }
    
    String changeString(int time) {
        int h = time / 60 / 60;
        time -= 60 * 60 * h;
        int m = time / 60;
        time -= 60 * m;
        
        String hStr = h < 10 ? "0" + h : h + "";
        String mStr = m < 10 ? "0" + m : m + "";
        String tStr = time < 10 ? "0" + time : time + "";
        return hStr + ":" + mStr + ":" + tStr;
    }
}