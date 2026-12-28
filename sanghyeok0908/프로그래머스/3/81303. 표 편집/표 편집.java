import java.util.*;

class Solution {
    
    class Node {
        int idx;
        Node up = null, down = null;
        
        Node(int idx) {
            this.idx = idx;
        }
    }
    
    Node[] nodes;
    Node cur;
    Stack<Node> removed = new Stack<>();
    
    public String solution(int n, int k, String[] cmd) {
        nodes = new Node[n];
        nodes[0] = new Node(0);
        cur = nodes[0];
        
        for (int i = 1; i < n; i++) {
            nodes[i] = new Node(i);
            nodes[i - 1].down = nodes[i];
            nodes[i].up = nodes[i - 1];
            
            if (i == k) {
                cur = nodes[i];
            }
        }
        
        for (String c : cmd) {
            String command = c.substring(0, 1);
            
            if (c.length() > 1) {
                move(command, Integer.parseInt(c.split(" ")[1]));
                continue;
            }
            
            if (command.equals("Z")) {
                rollback();
            } else {
                remove();   
            }
        }
        
        boolean[] result = new boolean[n];
        StringBuilder answer = new StringBuilder();
        Node tmp = cur;
        
        while(cur != null) {
            result[cur.idx] = true;
            cur = cur.up;
        }
        
        cur = tmp.down;
        while(cur != null) {
            result[cur.idx] = true;
            cur = cur.down;
        }
        
        for (int i = 0; i < n; i++) {
            if (result[i])
                answer.append("O");
            else
                answer.append("X");
        }
        return answer.toString();
    }
    
    void move(String cmd, int diff) {
        for (int i = 0; i < diff; i++) {
            if (cmd.equals("U")) {
                cur = cur.up;
            } else {
                cur = cur.down;
            }
        }
    }
    
    void rollback() {
        Node node = removed.pop();

        if (node.up != null)
            node.up.down = node;
        if (node.down != null)
            node.down.up = node;
    }
    
    void remove() {
        if (cur.up != null)
            cur.up.down = cur.down;
        if (cur.down != null)
            cur.down.up = cur.up;

        removed.push(cur);

        if (cur.down != null)
            cur = cur.down;
        else
            cur = cur.up;
    }
}