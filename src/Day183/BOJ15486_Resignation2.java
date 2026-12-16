package Day183;

// 기존 문제와 다른 부분은 전에는 N의 최대수가 15였다면
// 얘는 N 1~150만까지 범위 2^ 저 N을 넘으면 무조건 터져서
// dfs 방식이 아닌 다른 방식을 고민해봐야한다
// dp 방식을 고민해봐야함

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ15486_Resignation2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N  = Integer.parseInt(br.readLine());
        int[][] scedule =  new int[N+1][2];

        for(int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            scedule[i][0] = Integer.parseInt(st.nextToken());
            scedule[i][1] = Integer.parseInt(st.nextToken());
        }

        int[] dp =  new int[N + 2];

        for(int i = 1; i <= N; i++) {
            if((i + scedule[i][0]) <= N + 1 ){
                dp[i + scedule[i][0]] = Math.max(dp[i + scedule[i][0]], dp[i] + scedule[i][1]);
            }
            dp[i + 1] = Math.max(dp[i+1], dp[i]);
        }

        System.out.println(dp[N+1]);
    }
}