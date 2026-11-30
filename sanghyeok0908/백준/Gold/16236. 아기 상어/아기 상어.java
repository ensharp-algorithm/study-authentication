import java.util.*;
import java.io.*;

public class Main {

    static int[] dy = new int[] { -1, 0, 0, 1 };
    static int[] dx = new int[] { 0, -1, 1, 0 };
    static int N;
    static int[][] matrix;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int startY = 0, startX = 0;

        N = Integer.parseInt(br.readLine());
        matrix = new int[N][N];

        for (int i = 0; i < N; i++){
            String[] str = br.readLine().split(" ");
            for (int j = 0; j < N; j++) {
                matrix[i][j] = Integer.parseInt(str[j]);

                if (matrix[i][j] == 9) {
                    startY = i;
                    startX = j;
                    matrix[i][j] = 0;
                }
            }
        }
        
        int time = 0, shark = 2, cnt = 0;
        while(true) {
            int[] next = bfs(startY, startX, shark);

            if (next == null) {
                System.out.println(time);
                break;
            }

            time += next[0];
            matrix[next[1]][next[2]] = 0;
            startY = next[1];
            startX = next[2];
            cnt++;

            if (cnt == shark) {
                shark++;
                cnt = 0;
            }

            // System.out.printf("curTime=%d, cur=(%d,%d), size=%d, 잡아먹은개수=%d\n", time, startY, startX, shark, cnt);
        }
    }

    static int[] bfs(int startY, int startX, int shark) {
        boolean[][] visited = new boolean[N][N];
        Queue<int[]> queue = new ArrayDeque<>();
        Queue<int[]> result = new PriorityQueue<>((o1, o2) -> {
            if (o1[0] != o2[0])
                return Integer.compare(o1[0], o2[0]);
            if (o1[1] != o2[1])
                return Integer.compare(o1[1], o2[1]);
            return Integer.compare(o1[2], o2[2]);
        });

        visited[startY][startX] = true;
        queue.add(new int[] { startY, startX, 0 });

        while(!queue.isEmpty()) {
            int[] poll = queue.poll();

            for (int i = 0; i < 4; i++) {
                int y = poll[0] + dy[i];
                int x = poll[1] + dx[i];

                if (y < 0 || y >= N || x < 0 || x >= N 
                    || visited[y][x] || matrix[y][x] > shark) {
                    continue;
                }

                queue.add(new int[] { y, x, poll[2] + 1 });
                visited[y][x] = true;

                if (matrix[y][x] != 0 && matrix[y][x] < shark) {
                    result.add(new int[] { poll[2] + 1, y, x });
                }
            }
        }

        return result.isEmpty() ? null : result.poll();
    }
}