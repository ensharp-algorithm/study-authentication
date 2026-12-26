// import java.util.*;

class Solution {
    public int[] solution(int rows, int columns, int[][] queries) {
        int[] answer = new int[queries.length];
        int[][] matrix = new int[rows][columns];
        
        for (int i = 0; i < rows; i++) {
            int init = i * columns;
            
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = init + j + 1;
            }
        }
        
        for (int i = 0; i < queries.length; i++) {
            // for (int j = 0; j < rows; j++) {
            //     System.out.println(Arrays.toString(matrix[j]));
            // }   
            answer[i] = rotate(matrix, queries[i]);
        }
        return answer;
    }
    
    int rotate(int[][] matrix, int[] query) {
        int r1 = query[0] - 1;
        int c1 = query[1] - 1;
        int r2 = query[2] - 1;
        int c2 = query[3] - 1;
        int rowSize = c2 - c1 + 1;
        int colSize = r2 - r1 + 1;
        int a = matrix[r1 + 1][c1];
        int b = matrix[r1][c2];
        int c = matrix[r2][c2];
        int d = matrix[r2][c1];
        int min = Math.min(a, Math.min(b, Math.min(c, d)));
        
        while(c1 < c2) {
            matrix[r1][c2] = matrix[r1][c2 - 1];
            min = Math.min(min, matrix[r1][c2]);
            c2--;
        }
        c2 = query[3] - 1;
        
        while(r1 < r2) {
            matrix[r2][c2] = matrix[r2 - 1][c2];
            min = Math.min(min, matrix[r2][c2]);
            r2--;
        }
        r2 = query[2] - 1;
        matrix[r1 + 1][c2] = b;
        min = Math.min(min, matrix[r1 + 1][c2]);
        
        while(c1 < c2) {
            matrix[r2][c1] = matrix[r2][c1 + 1];
            min = Math.min(min, matrix[r2][c1]);
            c1++;
        }
        c1 = query[1] - 1;
        matrix[r2][c2 - 1] = c;
        min = Math.min(min, matrix[r2][c2 - 1]);
        
        while(r1 < r2) {
            matrix[r1][c1] = matrix[r1 + 1][c1];
            min = Math.min(min, matrix[r1][c1]);
            r1++;
        }
        r1 = query[0] - 1;
        matrix[r2 - 1][c1] = d;
        min = Math.min(min, matrix[r2 - 1][c1]);
        return min;
    }
}