import java.util.*;
import java.io.*;

public class Main {

    static int N, M;
    static int[][] matrix;
    static int answer;

    // 일자형
    static String[][] shape1 = {
        {"1111"},
        {"1", "1", "1", "1"}
    };

    // 정사각형
    static String[][] shape2 = {
        {"11", "11"}
    };

    // L자형
    static String[][] shape3 = {
        {"111", "100"},
        {"111", "001"},
        {"100", "111"},
        {"001", "111"},
        {"11", "10", "10"},
        {"11", "01", "01"},
        {"10", "10", "11"},
        {"01", "01", "11"}
    };

    // 계단형
    static String[][] shape4 = {
        {"110", "011"},
        {"011", "110"},
        {"10", "11", "01"},
        {"01", "11", "10"}
    };

    // T자형
    static String[][] shape5 = {
        {"111", "010"},
        {"010", "111"},
        {"10", "11", "10"},
        {"01", "11", "01"}
    };

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        matrix = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                matrix[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                check(i, j, shape1);
                check(i, j, shape2);
                check(i, j, shape3);
                check(i, j, shape4);
                check(i, j, shape5);

            }
        }

        System.out.println(answer);
    }

    static void check(int y, int x, String[][] shapes) {

        for (String[] shape : shapes) {

            int height = shape.length;
            int width = shape[0].length();

            if (y + height > N || x + width > M) {
                continue;
            }

            int sum = 0;

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {

                    if (shape[i].charAt(j) == '1') {
                        sum += matrix[y + i][x + j];
                    }
                }
            }

            answer = Math.max(answer, sum);
        }
    }
}