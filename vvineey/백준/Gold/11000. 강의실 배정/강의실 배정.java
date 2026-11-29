import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1,o2)->{
            if (o1[0] != o2[0]){
                return Integer.compare(o1[0],o2[0]);
            }
            return Integer.compare(o1[1],o2[1]);
        });

        for (int i = 0; i < n; i++){
            String[] str = br.readLine().split(" ");
            pq.offer(new int[]{Integer.parseInt(str[0]),Integer.parseInt(str[1])});
        }

        int cnt = 0;

        PriorityQueue<Integer> endTime = new PriorityQueue<>();

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            if (!endTime.isEmpty() && endTime.peek() <= current[0]) {
                endTime.poll();
                endTime.offer(current[1]);
            }

            else {
                endTime.offer(current[1]);
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}

