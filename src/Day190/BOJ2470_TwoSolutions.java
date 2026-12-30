package Day190;

// 산성 용액과, 알칼리성 용액 보유중
// 산성 용액은 1 ~ 10억
// 알칼리성 용액은 -1 ~ -10억
// 각 용액의 특성 값의 합 : 같은 값의 두 용액을 혼합한
// 용액의 특성 값

// 특성 값이 0에 가장 가까운 용액을 만들어내야됨
// 두 종료의 알칼리성 용액으로 만들수도 있고, 두 종료의 산성 용액으로
// 만들수도 있음

// 전체 용량수는 2에서 10만 이하
// 2중 for문은 100억

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ2470_TwoSolutions {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long[] arr = new long[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            arr[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr);

        long min_val = Integer.MAX_VALUE;

        int left = 0;
        int right = N -1;

        long[] answer = new long[2];

        while(left < right){
            long sum = arr[left] + arr[right];

            if(sum < 0){
                long diff = Math.abs(sum);
                if(diff < min_val){
                    min_val = diff;
                    answer[0] = left;
                    answer[1] = right;
                }
                left++;
            }
            else if(sum > 0){
                long diff = Math.abs(sum);
                if(diff < min_val){
                    min_val = diff;
                    answer[0] = left;
                    answer[1] = right;
                }
                right--;
            }
            else{
                answer[0] = left;
                answer[1] = right;
                break;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(arr[(int)answer[0]]).append(" ").append(arr[(int)answer[1]]);

        System.out.print(sb);
    }
}
