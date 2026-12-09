import java.util.*;
import java.io.*;

public class Main{

    static int[] dy = {1,-1,0,0};
    static int[] dx = {0,0,-1,1};
    static boolean[][][] visited;
    static int[][] matrix;
    static int answer;
    static int N,M;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        visited = new boolean[N][M][2];
        matrix = new int[N][M];

        for (int i = 0; i < N; i++){
            String str = br.readLine();
            for (int j = 0; j < M ; j++){
                matrix[i][j] = str.charAt(j) - '0';
            }
        }

        answer = bfs(new int[]{0,0,0,0}, new int[]{N-1,M-1,0});
        System.out.println(answer);
    }

    private static int bfs(int[] start, int[] goal){

        Queue<int[]> queue = new ArrayDeque<>();
        visited[start[0]][start[1]][start[2]] = true;
        queue.offer(start);

        while(!queue.isEmpty()){
            int[] current = queue.poll();
            int y = current[0];
            int x = current[1];
            int flag = current[2];
            int cnt = current[3];

//            System.out.println(y + " " + x + " " + flag + " " +  cnt);

            if (y == goal[0] && x == goal[1]){
                answer = current[2];
                return cnt +1;
            }

            for (int i = 0 ; i < 4; i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || ny < 0 || ny >= N || nx >= M){
                    continue;
                }

                //이미 벽을 뿌셨는데 벽을 만난 경우
                if (visited[ny][nx][flag] ||( flag == 1 && matrix[ny][nx] == 1)){
                    continue;
                }
                //벽을 뿌신적이 없는데 벽을 만난 경우
                if (flag == 0 && matrix[ny][nx] == 1) {
                    visited[ny][nx][1] = true;
                    queue.offer(new int[]{ny,nx,1,cnt+1});
                    continue;
                }

                visited[ny][nx][flag] = true;
                queue.offer(new int[]{ny,nx,flag,cnt+1});
            }
        }
        return -1;
    }
}