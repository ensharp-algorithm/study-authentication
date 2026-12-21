import java.util.*;

class Solution {
    
    int[] dy = new int[] { -1, 1, 0, 0 };
    int[] dx = new int[] { 0, 0, -1, 1 };
    
    public int[] solution(int m, int n, int[][] picture) {
        boolean[][] visited = new boolean[m][n];
        int cnt = 0, max = 0;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && picture[i][j] != 0) {
                    max = Math.max(max, bfs(m, n, picture, visited, i, j));
                    cnt++;
                }
            }
        }
        return new int[] { cnt, max };
    }
    
    int bfs(int m, int n, int[][] picture, 
            boolean[][] visited, int startY, int startX) {
        int result = 1;
        int initValue = picture[startY][startX];
        Queue<int[]> queue = new ArrayDeque<>();
        
        visited[startY][startX] = true;
        queue.add(new int[] { startY, startX });
        
        while(!queue.isEmpty()) {
            int[] poll = queue.poll();
            
            for (int i = 0; i < 4; i++) {
                int y = poll[0] + dy[i];
                int x = poll[1] + dx[i];
                
                if ( y < 0 || y >= m || x < 0 || x >= n || 
                    visited[y][x] || picture[y][x] != initValue) {
                    continue;
                }
                
                visited[y][x] = true;
                result++;
                queue.add(new int[] { y, x });
            }
        }
        return result;
    }
}