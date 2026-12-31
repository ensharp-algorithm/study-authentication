import java.util.*;
import java.io.*;

public class Main {

    static int N, M;
    static int[][] matrix;
    static List<int[]> cctvs = new ArrayList<>();
    static int[][] dy1 = { { 0 }, { 1 }, { 0 }, { -1 } }, dx1 = { { 1 }, { 0 }, { -1 }, { 0 }};
    static int[][] dy2 = { { 0, 0 }, { -1, 1 } }, dx2 = { { 1, -1 }, { 0, 0 } };
    static int[][] dy3 = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { -1, 0 } }, dx3 = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { 0, -1 }};
    static int[][] dy4 = { { -1, 0, 0 }, { 1, 0, 0 }, { -1, 1, 0 }, { -1, 1, 0 } }, dx4 = { { 0, -1, 1 }, { 0, -1, 1 }, { 0, 0, 1 }, { 0, 0, -1 } };
    static int[][] dy5 = { { -1, 0, 1, 0 } }, dx5 = { { 0, -1, 0, 1 } };
    static int[] maxDirCnt = { 0, 4, 2, 4, 4, 1 };
    static int min = Integer.MAX_VALUE;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        matrix = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                matrix[i][j] = Integer.parseInt(st.nextToken());

                if (matrix[i][j] != 0 && matrix[i][j] != 6) {
                    cctvs.add(new int[] { i, j });
                }
            }
        }
        
        dfs(0, new int[cctvs.size()]);
        System.out.println(min);
    }

    static void dfs(int depth, int[] arr) {
        if (depth == cctvs.size()) {
            // System.out.println(Arrays.toString(arr));

            int[][] copy = new int[N][M];

            for (int i = 0; i < N; i++) {
                copy[i] = matrix[i].clone();
            }

            for (int i = 0; i < arr.length; i++) {
                int[] cctv = cctvs.get(i);

                if (matrix[cctv[0]][cctv[1]] == 1) {
                    simulation(copy, dy1[arr[i]], dx1[arr[i]], cctv[0], cctv[1]);
                } else if (matrix[cctv[0]][cctv[1]] == 2) {
                    simulation(copy, dy2[arr[i]], dx2[arr[i]], cctv[0], cctv[1]);
                } else if (matrix[cctv[0]][cctv[1]] == 3) {
                    simulation(copy, dy3[arr[i]], dx3[arr[i]], cctv[0], cctv[1]);
                } else if (matrix[cctv[0]][cctv[1]] == 4) {
                    simulation(copy, dy4[arr[i]], dx4[arr[i]], cctv[0], cctv[1]);
                } else {
                    simulation(copy, dy5[arr[i]], dx5[arr[i]], cctv[0], cctv[1]);
                }
            }

            int cnt = 0;
            for (int i = 0; i < N; i++) {
                // System.out.println(Arrays.toString(copy[i]));
                for (int j = 0; j < M; j++) {
                    if (copy[i][j] == 0) {
                        cnt++;
                    }
                }
            }

            // System.out.println("cnt = " + cnt);

            if (min > cnt) {
                min = cnt;
            }
            return;
        }

        int[] cur = cctvs.get(depth);
        int max = maxDirCnt[matrix[cur[0]][cur[1]]];

        for (int i = 0; i < max; i++) {
            arr[depth] = i;
            dfs(depth + 1, arr);
        }
    }

    static void simulation(int[][] copy, int[] dy, int[] dx, int startY, int startX) {
        // System.out.println("dy = " + Arrays.toString(dy));
        // System.out.println("dx = " + Arrays.toString(dx));
        copy[startY][startX] = -1;

        for (int i = 0; i < dy.length; i++) {
            int y = startY + dy[i];
            int x = startX + dx[i];
            
            while(y >= 0 && y < N && x >= 0 && x < M && copy[y][x] != 6) {
                copy[y][x] = -1;
                y += dy[i];
                x += dx[i];
            }
        }
    }
}