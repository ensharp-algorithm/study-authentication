import java.util.*;

class Solution {
    
    Map<Integer, Integer>[][] matrix = new HashMap[101][101];
    
    public int solution(int[][] points, int[][] routes) {
        for (int i = 1; i <= 100; i++) {
            for (int j = 1; j <= 100; j++) {
                matrix[i][j] = new HashMap<>();
            }
        }
        
        for (int i = 0; i < routes.length; i++) {
            int time = 0;
            
            for (int j = 1; j < routes[i].length; j++) {
                int[] start = points[routes[i][j - 1] - 1];
                int[] end = points[routes[i][j] - 1];
                int y = start[0], x = start[1];    
                
                while(y != end[0]) {
                    matrix[y][x].put(time, matrix[y][x].getOrDefault(time, 0) + 1);
                    time++;
                    y = y < end[0] ? y + 1 : y - 1;
                }

                while(x != end[1]) {
                    matrix[y][x].put(time, matrix[y][x].getOrDefault(time, 0) + 1);
                    time++;
                    x = x < end[1] ? x + 1 : x - 1;
                }
            }
            
            int[] end = points[routes[i][routes[i].length - 1] - 1];
            matrix[end[0]][end[1]].put(time, matrix[end[0]][end[1]].getOrDefault(time, 0) + 1);
        }
        
        int answer = 0;
        
        for (int i = 1; i <= 100; i++) {
            for (int j = 1; j <= 100; j++) {
                
                for (Integer key : matrix[i][j].keySet()) {
                    int value = matrix[i][j].get(key);
                    
                    // System.out.printf("(%d,%d) t=%d, value=%d\n", i, j, key, value);
                    if (value > 1) {
                        answer++;
                    }
                }
            }
        }
        return answer;
    }
}