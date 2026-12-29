package Day189;

// 계단 오르기 게임
// 계단 아래 시작점 부터 계단 꼭대기의 위치한 도착점까지 도달
// 계단을 오르는 규칙
// 1. 계단은 한번에 한계단씩 또는 두 계단씩 오를 수 있음
// 2. 연속된 세계단을 모두 밟아서는 안됨, 단 시작점은 계단에 포함되지않음
// 3. 마지막 도착 계단은 반드시 밟아야함

// 계단의 갯수는 300이하의 자연수
// 300 * 300 (9만)
// 계단에 쓰여있는 점수 10000까지 가능하니 long도 생각해봐야할듯

// 처음엔 dfs로 생각을 했으나 그럴 경우 2번째 조건을 소화할 수있는
// 조건이 가능한지가 의문이라, dp로 누적합을 생각하는게 더 나은 조건
// 이라고 생각이 듬


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BOJ2579_ClimbStairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N + 1];

        for(int i = 1; i <= N; i++) {
            int num = Integer.parseInt(br.readLine());
            arr[i] = num;
        }

        int[] one = new int[N + 1];
        int[] two = new int[N + 1];

        one[1] = arr[1];
        two[1] = 0;

        if(N >= 2){
            one[2] = arr[2];
            two[2] = arr[1] + arr[2];
        }

        for(int i = 3; i <= N; i++){
            two[i] = one[i-1] + arr[i];
            one[i] = Math.max(one[i-2], two[i-2]) + arr[i];
        }

        System.out.println(Math.max(one[N], two[N]));
    }
}
