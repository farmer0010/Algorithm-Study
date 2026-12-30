package Day190;

// 스티커

// 스티커는 2행 N열로 배치되어있음
// 스티커 한장을 떼면 변을 공유하는 스티커는
// 찢어져서 사용할 수 없게 됨 (오른쪽, 왼쪽, 아래에 있는 스티커는 사용x)

// 즉 2n개의 스티커 중에서 점수의 합이 최대가 되면서 서로의
// 변을 공유하지않는 스티커 집합

// n은 1에서 10만 사이

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ9465_Sticker {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        int[][] sticker;
        int[][] dp;

        for (int i = 0; i < T; i++) {
            int n = Integer.parseInt(br.readLine());
            sticker = new int[2][n];
            dp = new int[3][n];

            for(int k = 0; k < 2; k++){
                StringTokenizer st = new StringTokenizer(br.readLine());

                for(int s = 0; s < n; s++){
                    sticker[k][s] = Integer.parseInt(st.nextToken());
                }
            }

            dp[0][0] = 0;
            dp[1][0] = sticker[0][0];
            dp[2][0] = sticker[1][0];

            for(int c= 1; c < n; c++){
                dp[0][c] = Math.max(dp[0][c-1], Math.max(dp[1][c-1], dp[2][c-1]));
                dp[1][c] = Math.max(dp[0][c-1], dp[2][c-1]) + sticker[0][c];
                dp[2][c] = Math.max(dp[0][c-1], dp[1][c-1]) + sticker[1][c];
            }

            System.out.println(Math.max(dp[0][n - 1], Math.max(dp[1][n -1], dp[2][n -1])));
        }
    }
}
