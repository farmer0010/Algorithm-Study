package Day180;

// N개의 높이가 서로 다른 탑을 수평 직선
// 왼쪽으로 부터 오른쪽 방향으로 차례를 세우고
// 각 꼭대기에 송신기를 설치함

// 여기에서 이제 왼쪽 방향으로 발사를 하는데
// 부딫힌 부분은 수신했다라고 한다
// 근데 N이 1이상 50만 이하이고
// 탑들의 높이도 1 ~ 10억까지라 단순 반복 비교로 하면
// 시간 제한에서 어려움이 있어 어떻게 할지 생각을 해봐야할듯

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class BOJ2493_Tower {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        int[] answer = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Stack<Integer> stack = new Stack<>();

        for(int i = arr.length -1; i >= 0; i--){
            while(!stack.isEmpty() && arr[i] > arr[stack.peek()]){
                int n = stack.pop();
                answer[n] = i + 1;
            }
            stack.push(i);
        }

        while(!stack.isEmpty()){
            int n = stack.pop();
            answer[n] = 0;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i++){
            if(i == N -1){
                sb.append(answer[i]);
            }
            else{
                sb.append(answer[i]).append(" ");
            }
        }

        System.out.println(sb.toString());
    }
}
