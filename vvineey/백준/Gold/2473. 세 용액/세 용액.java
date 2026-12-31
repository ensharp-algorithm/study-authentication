import java.util.*;
import java.io.*;

public class Main{


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        long[] arr =  new long[N];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0 ; i < N; i++){
            arr[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));

        long minTotal = Long.MAX_VALUE;
        long[] answer = new long[3];

        for (int mid = 1; mid < N - 1; mid++){
//            System.out.println("중앙값 " + arr[mid]);

            int left = 0;
            int right = N-1;
            long now = 0;

            while (left < mid && right > mid){

                now = (arr[left] +arr[mid] + arr[right]);
//                System.out.println("> " +  arr[left] + " "+ arr[right] + " = " + now);

                if (Math.abs(now) < minTotal){
                    answer[0] = arr[left];
                    answer[1] = arr[mid];
                    answer[2] = arr[right];

                    minTotal = Math.abs(now);
                }

                if (now < 0){
                    left++;
                }
                if (now > 0){
                    right--;
                }

                if (now == 0){

                    System.out.println(answer[0] + " " + answer[1] + " "+ answer[2]);
                    return;
                }


            }
        }

        System.out.println(answer[0] + " " + answer[1] + " "+ answer[2]);
    }
}



