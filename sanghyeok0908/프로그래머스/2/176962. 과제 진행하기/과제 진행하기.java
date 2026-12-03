import java.util.*;

class Solution {

    class Node {
        
        String name;
        int start, playTime;
        
        Node(String[] plan) {
            this.name = plan[0];
            this.start = parseTime(plan[1]);
            this.playTime = Integer.parseInt(plan[2]);
        }
    }
    
    public String[] solution(String[][] plans) {
        int n = plans.length;
        Queue<Node> queue = new PriorityQueue<>((o1, o2) -> Integer.compare(o1.start, o2.start));
        Deque<Node> stack = new ArrayDeque<>();
        
        for (String[] plan : plans) {
            queue.add(new Node(plan));
        }
        
        String[] result = new String[n];
        int idx = 0;
        Node cur = queue.poll();
        int time = cur.start;
        
        while(idx < n) {
            // 아직 새로운 과제가 남았다면
            if (!queue.isEmpty()) {
                int nextTime = time + cur.playTime;
                
                // cur이 새로운 과제 전까지 못 끝낸다면
                if (nextTime > queue.peek().start) {
            
                    cur.playTime -= queue.peek().start - time;
                    stack.addLast(cur);
                    cur = queue.poll();
                    time = cur.start;
                } else {
                    
                    result[idx++] = cur.name;
                    
                    if (!stack.isEmpty()) {
                        cur = stack.pollLast(); 
                        time = nextTime;
                    } else {
                        cur = queue.poll();
                        time = cur.start;
                    }
                }
                continue;
            }
            
            result[idx++] = cur.name;
            
            if (!stack.isEmpty()) {
                cur = stack.pollLast();
            }
        }
        return result;
    }
    
    int parseTime(String time) {
        String[] split = time.split(":");
        int h = Integer.parseInt(split[0]);
        int m = Integer.parseInt(split[1]);
        return h * 60 + m;
    }
}