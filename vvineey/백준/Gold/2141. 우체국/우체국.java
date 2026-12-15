import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] matrix = new int[N][2];

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            matrix[i][0] = Integer.parseInt(st.nextToken());
            matrix[i][1] = Integer.parseInt(st.nextToken());
        }


        Arrays.sort(matrix, (o1, o2) -> {
            return Integer.compare(o1[0], o2[0]);
        });

        int left = 0;
        int right = N - 1;

        while (left < right) {

            if (matrix[left][1] < matrix[right][1]) {

                matrix[right][1] -= matrix[left][1];
                
                left++;

            } 
            
            else {

                matrix[left][1] -= matrix[right][1];
                right--;
            }
        }

        System.out.println(matrix[left][0]);
    }
}