package Day180;

// 디스크 컨트롤러

// 하드 디스크는 한번에 하나의 작업만 수행가능
// 우선 순위 디스크 컨트롤러를 이용한다 가정

// 작업 요청 : 번호, 요청 시각, 작업의 소요시간
// hd가 작업을 하고있지않고 대기큐가 비어있지않다면 하드 디스크한테 작업을 시킴
// 작업의 소요시간이 짧은 것, 작업의 요청시간이 빠른것, 작업의 번호가 작은 것 순으로 우선
// 순위가 높음 (정렬 기준)
// 작업을 마치는 시점과 다른 작업 요청이 들어오는 시점이 겹친다면 작업을 마치지마자
// 우선 순위가 높은 작업을 시킴
// 모든 요청의 작업 반환 시간의 평균을 구해야함 (작업 반환 시간 = 작업 종료시간 - 요청 시각)

// 크기 jobs의 크기 500
// 근데 얘를 클래스로 만들지, 아니면 람다 정렬 식에만 처리할지 고민되는 정도
// 처리의 형태는 동일, 우선 순위 큐 사용
// 만들다보니 클래스로 굳이 만드니 더 복잡해지긴 하지만 정렬 연습한다 생각하고 구현 이어가보는걸로

import java.util.*;

class DiskController {
    class Node implements Comparable<Node> {
        int index;
        int a_time;
        int r_time;

        public Node(int index, int r_time, int a_time) {
            this.index = index;
            this.a_time = a_time;
            this.r_time = r_time;
        }

        public int compareTo(Node o) {
            if (this.a_time == o.a_time) {
                if (this.r_time == o.r_time) {
                    return this.index - o.index;
                }
                return this.r_time - o.r_time;
            }
            return this.a_time - o.a_time;
        }
    }

    public int solution(int[][] jobs) {
        int n = jobs.length;
        ArrayList<Node> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new Node(i, jobs[i][0], jobs[i][1]));
        }
        list.sort((a, b) -> a.r_time - b.r_time);

        PriorityQueue<Node> pq = new PriorityQueue<>();
        int index = 0;
        int count = n;
        int time = 0;
        int answer = 0;

        while (count > 0) {
            while (index < n && list.get(index).r_time <= time) {
                pq.offer(list.get(index));
                index++;
            }

            if (pq.isEmpty()) {
                time = list.get(index).r_time;
                continue;
            }

            Node cur = pq.poll();
            time += cur.a_time;
            answer += time - cur.r_time;
            count--;
        }
        return answer / n;
    }
}
