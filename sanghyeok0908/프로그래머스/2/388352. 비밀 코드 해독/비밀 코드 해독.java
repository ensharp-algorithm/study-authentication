import java.util.*;

class Solution {
    
    int answer = 0;
    
    public int solution(int n, int[][] q, int[] ans) {
        bruthForce(n, q, ans, new HashSet<>(), 0, 1);
        return answer;
    }
    
    void bruthForce(int n, int[][] q, int[] ans, Set<Integer> set, int depth, int start) {
        if (depth == 5) {
            for (int i = 0; i < ans.length; i++) {
                int cnt = 0;
                
                for (int j = 0; j < q[i].length; j++) {
                    if (set.contains(q[i][j])) {
                        cnt++;
                    }
                }
                
                if (cnt != ans[i]) {
                    return;
                }
            }
            
            answer++;
            return;
        }
        
        for (int i = start; i <= n; i++) {
            set.add(i);
            bruthForce(n, q, ans, set, depth + 1, i + 1);
            set.remove(i);
        }
    }
}