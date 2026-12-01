package Day176;

// 배달
// 각 마을은 양방향으로 통행 가능
// 도로를 지나갈 떄 걸리는 시간은 도로별로 다름
// 현재 1번 마을에서 시작하고 N개의 마을중에서 k 시간 이하로 배달이
// 가능한 곳에서만 주문 받으려고함

// 다익스트라로 풀면 될듯함

import java.util.*;

class Delivery {
    class Node implements Comparable<Node> {
        int dest;
        int cost;

        public Node(int dest, int cost){
            this.dest = dest;
            this.cost = cost;
        }

        public int compareTo(Node o){
            return this.cost - o.cost;
        }
    }
    ArrayList<ArrayList<Node>> lst = new ArrayList<>();
    private final int INF = 1000000000;
    int[] dist;

    public int solution(int N, int[][] road, int K) {
        int answer = 0;

        dist = new int[N+1];

        for(int i = 0; i <= N; i++){
            lst.add(new ArrayList<>());
            dist[i] = INF;
        }

        System.out.println(dist.length);

        for(int r = 0; r < road.length; r++){
            int start = road[r][0];
            int dest = road[r][1];
            int cst = road[r][2];

            lst.get(start).add(new Node(dest, cst));
            lst.get(dest).add(new Node(start, cst));
        }

        dist[1] = 0;
        daikstra(1, 0, N);

        for(int i = 0; i < dist.length ; i++){
            if(K >= dist[i]){
                answer++;
            }
        }

        return answer;
    }

    public void daikstra (int sp, int cost, int N){
        PriorityQueue<Node> pq = new PriorityQueue<>();

        pq.offer(new Node(sp, cost));

        while(!pq.isEmpty()){
            Node cur = pq.poll();

            int dst = cur.dest;
            int cst = cur.cost;

            for(Node next : lst.get(dst)){
                if(cst > dist[dst]){
                    continue;
                }

                if(dist[next.dest] > cst + next.cost){
                    dist[next.dest] = cst + next.cost;
                    pq.offer(new Node(next.dest , dist[next.dest]));
                }
            }
        }
    }
}
