package Day188;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

// 정렬된 두 묶음 카드 숫자 a,b가 있고
// 보통 두 묶음을 합쳐서 하나로 만드는데 a+b번의 비교가 필요함
// ex 20 ,  30 (50번의 비교가 필요함)

// 최대 10만까지 주어짐, (이중 for문 100억 - > 효율적으로 처리
// 필요)
// 단순 작은 순으로 정렬해서 크기를 더하며 비교하는게 최선이 아닌가?
// 말고 예외 부분이 있을지 생각해봐야함
// 처음에 문제를 잘못 이해해서 순차합으로 품 (근데 매번 가장 작은 2개의
// 수를 도출해야하니 방식을 바꿔야함)

public class BOJ1715_CardSort {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int k = 0; k < N; k++){
            int n = Integer.parseInt(br.readLine());
            pq.offer(n);
        }

        if(pq.size() == 1){
            System.out.print(0);
            return;
        }

        int sum = 0;
        while(!pq.isEmpty() && pq.size() > 1){

            int n1 = pq.poll();
            int n2 = pq.poll();

            pq.offer(n1 + n2);
            sum += (n1 + n2);
        }

        System.out.println(sum);
    }
}
