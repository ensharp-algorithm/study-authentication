import java.util.*;
import java.io.*;

public class Main{

    static int[] root;

    static class Edge {
        int from;
        int to;
        int cost;

        public Edge(int from, int to, int cost) {
            this.from = from;
            this.to = to;
            this.cost = cost;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        //초기화
        root = new int[N+1];
        for (int i = 1; i <= N; i++){
            root[i] = i;
        }

        //비용이 가장 작은 간선 우선
        PriorityQueue<Edge> pq = new PriorityQueue<>(
                (o1, o2) -> Integer.compare(o1.cost, o2.cost)
        );

        //큐에 넣기 
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            pq.offer(new Edge(from, to, cost));
        }

        //현재 마을의 수
        int cnt = N;
        int answer = 0;
        
        //현재 마을의 수가 2개가 되면 종료 
        while (!pq.isEmpty() && cnt > 2) {
            Edge current = pq.poll();
            
            if (union(current.from, current.to)) {
                answer += current.cost;
                cnt--;
            }
        }

        System.out.println(answer);

    }

    private static int find(int x){
        if (root[x] == x){
            return x;
        }

        return root[x] = find(root[x]);
    }

    private static boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY){
            return false;
        }

        root[rootX] = rootY;
        return true;
    }
}