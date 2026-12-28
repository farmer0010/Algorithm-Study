package Day188;

// 연속합

// n개의 정수로 이루어진 임의의 수열이 주어지고
// 우리는 이중 연속된 몇개의 수를 선택해서 가장 큰 합을 구하려고함
// 단 수는 1개 이상 선택

// 정수 n은 10만 (단순 2중 for문 100억까지 -> 터짐)
// 모든 경우의 수를 다 구하며 하기엔 어려움이 있음
// 슬라이딩 윈도우 방식, 투포인터 점점 변환시키면서 갱신을 시켜야할 것
// 같다는 감이긴함 근데 이거는 갱신 시키는 부분에 어떤 시점에 갱신을
// 하냐? 그게 문제임 -> 근데 음수가 또 있으니 그게 또 안되는 방식임
// 정해진 구간이나, 그런 부분에서 애매하긴해서

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1912_ContinuousSum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0; i < arr.length; i++){
            if(sum < 0){
                sum = 0;
            }
            sum += arr[i];
            if(sum > max){
                max = sum;
            }
        }
        System.out.println(max);
    }
}
