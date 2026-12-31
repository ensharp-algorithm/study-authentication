import java.util.*;
import java.io.*;

public class Main {

    static int N;
    static int[] arr;
    static boolean[] used;
    static long answerValue = Long.MAX_VALUE;
    static int[] answer = new int[3];

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        arr = new int[N];
        used = new boolean[N];
        String[] split = br.readLine().split(" ");
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(split[i]);
        }

        Arrays.sort(arr);

        for (int mid = 1; mid < N - 1; mid++) {
            int left = 0, right = N - 1;

            while(left < mid && mid < right) {
                long sum = (long)arr[mid] + arr[left] + arr[right];
                long absSum = Math.abs(sum);

                if (absSum < answerValue) {
                    answerValue = absSum;
                    answer[0] = arr[left];
                    answer[1] = arr[mid];
                    answer[2] = arr[right];
                }

                if (sum > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }

        System.out.printf("%d %d %d\n", answer[0], answer[1], answer[2]);
    }


}