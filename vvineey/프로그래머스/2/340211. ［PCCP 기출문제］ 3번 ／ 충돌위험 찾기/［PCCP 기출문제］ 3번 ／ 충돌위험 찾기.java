import java.util.*;

class Solution {
    
    int[] dy = {1,-1,0,0};
    int[] dx = {0,0,-1,1};
    int answer;
    List<int[]>[] paths;
     boolean[][] visited;
    
    public int solution(int[][] points, int[][] routes) {
        
        paths = new ArrayList[routes.length];
        
        for (int i = 0; i < routes.length;i++){
            paths[i] = new ArrayList<>();
        }
        
        answer = 0;
        
        int len = Integer.MIN_VALUE;
        
        for (int i = 0; i < routes.length; i++){

            paths[i].addFirst(points[routes[i][0]-1]);
            
             for (int j = 0; j < routes[i].length-1; j++){
                visited = new boolean[101][101];
                
                bfs(i, points[routes[i][j]-1] , points[routes[i][j+1]-1]);
            }
            len = Math.max(len,paths[i].size());
        }
        
        for (int i = 0; i < len; i++){
            HashMap<List<Integer>, Integer> hm = new HashMap<>();
            
            for (int j = 0; j < paths.length;j++){
                if (paths[j].size() <= i){
                    continue;
                }
            
                List<Integer> key = List.of(paths[j].get(i)[0], paths[j].get(i)[1]);

                hm.put(key, hm.getOrDefault(key, 0) + 1);
            }

            
            for (int value : hm.values()) {
                if (value > 1) {
                    answer++;
                }
            }
        }
     
        return answer;
    }
    
    
    
    private void bfs(int robot, int[] start , int[] goal){

        Queue<int[]> queue = new ArrayDeque<>();
        int[][][] parent = new int[101][101][2];
        
        visited[start[0]][start[1]] = true;
        queue.offer(start);
        
        while(!queue.isEmpty()){
            int[] current = queue.poll();
            if (current[0] == goal[0] && current[1] == goal[1]){
                break;
            }
            for(int i = 0; i < 4; i++){
                int ny = current[0] + dy[i];
                int nx = current[1] + dx[i];
                
                if (ny < 0 || nx < 0 || ny >= 101 || nx >= 101 || visited[ny][nx]){
                    continue;
                }
                
                visited[ny][nx] = true;
                queue.offer(new int[]{ny,nx});
                parent[ny][nx][0] = current[0];
                parent[ny][nx][1] = current[1];
            }
        }
        
        List<int[]> path = new ArrayList<>();

        int[] current = goal;

        while (!(current[0] == start[0] && current[1] == start[1])) {
            path.add(current);
            current = parent[current[0]][current[1]];
        }

        Collections.reverse(path);
        
        for (int[] p : path) {
            paths[robot].add(p);
        }
    }
}
