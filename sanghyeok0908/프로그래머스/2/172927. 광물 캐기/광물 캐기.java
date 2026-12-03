import java.util.*;

class Solution {
    
    int answer = Integer.MAX_VALUE;
    
    public int solution(int[] picks, String[] minerals) {
        int[] tmp = new int[minerals.length];
        
        for (int i = 0; i < minerals.length; i++) {
            if (minerals[i].equals("diamond")) {
                tmp[i] = 1;
            } else if (minerals[i].equals("iron")) {
                tmp[i] = 2;
            } else if (minerals[i].equals("stone")) {
                tmp[i] = 3;
            }    
        }
        bruthForce(picks, tmp, 0, new int[picks[0] + picks[1] + picks[2]], 0, 0, 0);
        return answer;
    }
    
    int play(int[] minerals, int[] arr) {
        int result = 0;
        
        for (int i = 0, j = 0; i < minerals.length && j < arr.length; i++) {
            if (minerals[i] == 1) {
                result += (arr[j] == 1 ? 1 : arr[j] == 2 ? 5 : 25);
            } else if (minerals[i] == 2) {
                result += (arr[j] == 1 || arr[j] == 2 ? 1 : 5);
            } else {
                result += 1;
            }
            
            if ((i + 1) % 5 == 0) {
                j++;
            }
        }
        return result;
    }
    
    void bruthForce(int[] picks, int[] minerals, int depth, int[] arr, 
                    int diamond, int iron, int stone) {
        
        if (diamond + iron + stone == picks[0] + picks[1] + picks[2]) {
            // System.out.println(Arrays.toString(arr));
            
            int result = play(minerals, arr);
            answer = Math.min(answer, result);
            return;
        }
        
        int[] copy = arr.clone();
        
        if (diamond < picks[0]) {
            copy[depth] = 1;
            bruthForce(picks, minerals, depth + 1, copy, diamond + 1, iron, stone);
        }
        if (iron < picks[1]) {
            copy[depth] = 2;
            bruthForce(picks, minerals, depth + 1, copy, diamond, iron + 1, stone);
        }
        if (stone < picks[2]) {
            copy[depth] = 3;
            bruthForce(picks, minerals, depth + 1, copy, diamond, iron, stone + 1);
        }
    }
}