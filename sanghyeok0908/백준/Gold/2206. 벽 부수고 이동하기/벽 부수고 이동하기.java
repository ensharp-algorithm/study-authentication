import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] split = br.readLine().split(" ");
        int N = Integer.parseInt(split[0]);
        int M = Integer.parseInt(split[1]);
        int[][] matrix = new int[N][M];

        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            for (int j = 0; j < M; j++) {
                matrix[i][j] = Integer.parseInt(str.substring(j, j + 1));
            }
        }

        int[] dy = new int[] { -1, 1, 0, 0 };
        int[] dx = new int[] { 0, 0, -1, 1 };
        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][][] visited = new boolean[N][M][2];
        
        queue.add(new int[] { 0, 0, 1, 0 });
        visited[0][0][0] = true;

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();

            if (cur[0] == N - 1 && cur[1] == M - 1) {
                System.out.println(cur[2]);
                return;
            }

            for (int i = 0; i < 4; i++) {
                int y = cur[0] + dy[i];
                int x = cur[1] + dx[i];

                if (y < 0 || y >= N || x < 0 || x >= M) {
                    continue;
                }

                if (matrix[y][x] == 0 && !visited[y][x][cur[3]]) {

                    visited[y][x][cur[3]] = true;
                    queue.add(new int[] { y, x, cur[2] + 1, cur[3] });

                } else if (cur[3] == 0 && !visited[y][x][1]) {
                    visited[y][x][1] = true;
                    queue.add(new int[] { y, x, cur[2] + 1, 1 });
                }
                
            }
        }

        System.out.println("-1");
    }
}