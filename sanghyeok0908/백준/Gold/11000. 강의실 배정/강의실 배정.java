import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N][2];

        for (int i = 0; i < N; i++){
            String[] str = br.readLine().split(" ");
            arr[i][0] = Integer.parseInt(str[0]);
            arr[i][1] = Integer.parseInt(str[1]);
        } 

        Arrays.sort(arr, (o1, o2) -> {
            if (o1[0] != o2[0]) {
                return Integer.compare(o1[0], o2[0]);
            }
            return Integer.compare(o1[1], o2[1]);
        });
        
        Queue<Integer> queue = new PriorityQueue<>();
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            if (queue.isEmpty() || queue.peek() > arr[i][0]) {
                cnt++;
                queue.add(arr[i][1]);
            } else {
                int poll = queue.poll();
                queue.add(arr[i][1]);
            }
        }

        System.out.println(cnt);
    }
}