import java.util.*;

class Solution {
    
    int[] dy = new int[] { -1, 1, 0, 0 };
    int[] dx = new int[] { 0, 0, -1, 1 };
    
    class Node {
        int y, x;
        char ch;
        boolean isPoll = false, canPoll = false;
        
        Node(int y, int x, char ch) {
            this.y = y;
            this.x = x;
            this.ch = ch;
        }
    }
    
    int n, m;
    Node[][] matrix;
    
    public int solution(String[] storage, String[] requests) {
        n = storage.length;
        m = storage[0].length();
        matrix = new Node[n][m];
        
        for (int i = 0; i < n; i++) {
            char[] tmp = storage[i].toCharArray();
            
            for (int j = 0; j < m; j++) {
                matrix[i][j] = new Node(i, j, tmp[j]);
                
                if (i == 0 || i == n - 1) {
                    matrix[i][j].canPoll = true;
                }
            }
            
            if (i != 0 && i != n - 1) {
                matrix[i][0].canPoll = true;
                matrix[i][m - 1].canPoll = true;
            }
        }
        
        int cnt = 0;
        for (String req : requests) {
            char ch = req.charAt(0);
            Queue<int[]> jobs = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (ch != matrix[i][j].ch || matrix[i][j].isPoll) {
                        continue;
                    }
                    
                    if (req.length() == 1 && !matrix[i][j].canPoll) {
                        continue;
                    }
                    
                    matrix[i][j].isPoll = true;
                    cnt++;
                    
                    if (matrix[i][j].canPoll) {
                        jobs.add(new int[] { i, j });
                    }
                }
            }
            
            if (!jobs.isEmpty()) {
                bfs(jobs);
            }
        }
        return n * m - cnt;
    }
    
    void bfs(Queue<int[]> queue) {
        boolean[][] visited = new boolean[n][m];
        
        while(!queue.isEmpty()) {
            int[] poll = queue.poll();
            int startY = poll[0];
            int startX = poll[1];
            
            for (int i = 0; i < 4; i++) {
                int y = startY + dy[i];
                int x = startX + dx[i];
                
                if (y < 0 || y >= n || x < 0 || x >= m || visited[y][x]) {
                    continue;
                }
                
                visited[y][x] = true;
                matrix[y][x].canPoll = true;
                
                if (matrix[y][x].isPoll) {
                    queue.add(new int[] { y, x });
                }
            }   
        }
    }
}