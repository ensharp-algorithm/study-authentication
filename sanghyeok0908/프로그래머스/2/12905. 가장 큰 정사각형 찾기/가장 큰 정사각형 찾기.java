import java.util.*;

class Solution {
    
    public int solution(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        int[][] prefixSum = new int[m + 1][n + 1];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                prefixSum[i + 1][j + 1] = prefixSum[i + 1][j] + prefixSum[i][j + 1] - prefixSum[i][j] + board[i][j];
            }
        }
        
        // for (int i = 0; i <= m; i++) {
        //     System.out.println(Arrays.toString(prefixSum[i]));
        // }
        
        int left = 0;
        int right = m > n ? m : n;
        
        while(left <= right) {
            int mid = (left + right) / 2;
            boolean flag = false;
            
            // System.out.println("mid = " + mid);
            
            for (int r1 = 0; r1 <= m - mid; r1++) {
                for (int c1 = 0; c1 <= n - mid; c1++) {
                    int r2 = r1 + mid - 1;
                    int c2 = c1 + mid - 1;
                    int value = prefixSum[r2 + 1][c2 + 1] - prefixSum[r2 + 1][c1] - prefixSum[r1][c2 + 1] + prefixSum[r1][c1];
                    
                    // System.out.printf("(%d,%d) (%d,%d) : value=%d\n", r1, c1, r2, c2, value);
                    
                    if (mid * mid == value) {
                        flag = true;
                    }
                }
            }
            
            if (flag) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return (left - 1) * (left - 1);
    }
}