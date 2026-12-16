package Day183;

// 퇴사
// N + 1이 되는날 퇴사를 하기 위해 남은 N일동안
// 최대한 많은 상담을 하려고함
// 비서는 하루에 하나씩 서로 다른 사람의 상담을 잡아놓음

// N의 최대의 경우는 15임 일단 저 표를 만들어주고
// dfs를 통해 이익을 누적하며 생각해봐야 할것같음 (근데 마지막 값이
// 아닌 그 범위 내에서 최대값이 가장 큰거로 답안을 도출하면 됨)
// 그리디를 통해 그 순간의 이익을 생각하기에는 맞지않음

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ14501_Resignation {
    static int answer = 0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());


        int[][] scedule = new int[N+1][2];
        for(int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());

            scedule[i][0] = Integer.parseInt(st.nextToken());
            scedule[i][1] = Integer.parseInt(st.nextToken());
        }

        dfs_charge(1,0, scedule, N);

        System.out.println(answer);
    }

    public static void dfs_charge(int index, int sum, int[][] scedule, int N) {
        if(index == N + 1) {
            answer = Math.max(answer, sum);
            return;
        }

        if(index + scedule[index][0] <= N + 1) {
            dfs_charge(index + scedule[index][0], sum + scedule[index][1] , scedule, N);
        }
        dfs_charge(index + 1, sum, scedule, N);
    }
}
