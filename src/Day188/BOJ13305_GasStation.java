package Day188;

// 어떤 나라의 N개의 도시가 있음

// 기름 통의 크기는 무제한,  1km 마다 1리터의 기름 사용
// 원 안의 숫자는 그 도시의 주유소 리터당 가격

// 각 도시에 있는 주요소의 기름 가격과, 각 도시를 연결하는 도로의
// 길이를 입력 받아 제일 왼쪽 도시에서 제일 오른쪽 도시로 이동하는
// 최소의 비용을 계산

// 10만 * 10만 -> 100억 (제한 시간 2초 이중 for문 불가능)
// 일단 무조건 첫 도시에서 다음 도시까지는 기본 default 지불값
// 이후는 최소로 해야함
// 누적합을 활용한 최소값을 뽑아내야하지 않을까?
// 누적합 보다는 계속 얼마나 사용할 수 있는지 확장범위를 증감하는게
// 핵심

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class BOJ13305_GasStation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] lens = new int[N-1];
        int[] cost = new int[N];
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N - 1; i++){
            lens[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            cost[i] = Integer.parseInt(st.nextToken());
        }

        long answer = 0;

        for(int i = 0; i < lens.length; i++){
            pq.offer(cost[i]);

            answer += ((long)pq.peek() * lens[i]);
        }

        System.out.println(answer);
    }
}
