import java.util.*;

class Solution {
    
    int[] dy = new int[] { -1, 1, 0, 0 };
    int[] dx = new int[] { 0, 0, -1, 1 };

    public int[] solution(String[][] places) {
        int[] answer = new int[5];
        
        for (int i = 0; i < 5; i++) {
            char[][] matrix = new char[5][5];
            
            for (int j = 0; j < 5; j++) {
                matrix[j] = places[i][j].toCharArray();
            }
            // System.out.println("i = " + i);
            answer[i] = calculate(matrix);
        }
        return answer;
    }
    
    int calculate(char[][] matrix) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                
                if (matrix[i][j] == 'P' && 
                   !bfs(matrix, i, j)) {
                    return 0;
                }
            }
        }
        return 1;
    }
    
    boolean bfs(char[][] matrix, int startY, int startX) {
        int[][] dist = new int[5][5];
        Queue<int[]> q = new ArrayDeque<>();
        
        for (int i = 0; i < 5; i++) {
            Arrays.fill(dist[i], 25);
        }
        
        dist[startY][startX] = 0;
        q.add(new int[] { startY, startX, 0, 0 });
        
        // System.out.printf("start (%d,%d)\n", startY, startX);
        
        while(!q.isEmpty()) {
            int[] poll = q.poll();
            
            for (int i = 0; i < 4; i++) {
                int y = poll[0] + dy[i];
                int x = poll[1] + dx[i];
                int d = poll[2] + 1;
                
                if (y < 0 || y >= 5 || x < 0 || x >= 5) {
                    continue;
                }
                
                if (dist[y][x] < d || d > 2) {
                    continue;
                }
                
                dist[y][x] = d;
                
                if (matrix[y][x] == 'P') {
                    
                    if (poll[3] == 1 || d == 1) {
                        // System.out.printf("false (%d,%d) 거리=%d\n", y, x, dist);
                        return false;
                    }
                } else if (matrix[y][x] == 'X') {
                    q.add(new int[] { y, x, d, 0 });
                } else {
                    q.add(new int[] { y, x, d, 1 });
                }
            }
        }
        return true;
    }
}