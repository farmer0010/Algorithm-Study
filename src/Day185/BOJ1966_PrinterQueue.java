package Day185;

// 중요도로 판단하여 프린트기가 프린트를 출력하게 하고
// 중요도는 1에서 9, 우리는 우선 순위 큐를 활용하여 이 문제를
// 해결해야함

// 첫 줄에는 테스트 케이수 수 주어짐
// 테스트 케이스 첫줄 : 문서의 갯수, 궁금한 문서가 큐에
// 몇번째에 놓여있는지 주어짐
// 테스트 케이스 두번쨰 줄 : 문서의 중요도가 순서대로 나열
// 문서의 갯수 1 ~ 100 크게 시간 복잡도를 보지는 않아도되지만
// 우선 순위 정렬하면서 조금 봐야할듯

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ1966_PrinterQueue {
    static class Node implements Comparable<Node> {
        int p;
        int index;

        public Node(int p, int index){
            this.p = p;
            this.index = index;
        }

        @Override
        public int compareTo(Node o) {
            return o.p - this.p;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        ArrayList<Integer> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < T; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            PriorityQueue<Node> pq = new PriorityQueue<>();
            Queue<Node> line = new LinkedList<>();

            st = new StringTokenizer(br.readLine());
            for(int k = 0; k < N; k++){
                Node node = new Node(Integer.parseInt(st.nextToken()), k);

                pq.offer(node);
                line.offer(node);
            }
            int count = 0;

            while(!line.isEmpty()){
               Node cur = line.poll();
               int curP = cur.p;
               int curIndex = cur.index;

               if(curP == pq.peek().p){
                   pq.poll();
                   count++;
                   if(curIndex == M){
                       list.add(count);
                       break;
                   }
               }
               else{
                   line.offer(cur);
               }
            }
        }

        for(int i = 0; i < list.size(); i++){
            if(i != list.size()-1){
                sb.append(list.get(i)).append("\n");
            }
            else{
                sb.append(list.get(i));
            }
        }
        System.out.print(sb);
    }
}
