package Day182;

// 기능 개발

// 각 기능은 진도가 100% 일떄 서비스에 반영할 수 있음
// 각 기능의 개발 속도는 모두 다르기 때문에
// 먼저 배포되어야하는 순서대로 작업의 진도가 적힌 정수 배열과, 각 작업의 개발 속도가 주어질 때
// 각 배포마다 몇개의 기능이 배포되는지를 리턴

// 큐 이용해서 모아서 한번에 처리함
// 우리는 주어진 두 배열을 통해서 각 작업이 며칠 걸리는지를 먼저 정리하고
// 그것에 맞게 언제 배포되는지, 언제 대기하는지 그 두 부분을 처리하는게 중요해보임

import java.util.*;

class FunctionDevelopment {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] work = new int[progresses.length];

        for(int i = 0; i < progresses.length; i++){
            int div = (100 - progresses[i]) / speeds[i];
            int remain = (100 - progresses[i]) % speeds[i];

            if(remain != 0){
                div += 1;
            }

            work[i] = div;
        }

        ArrayList<Integer> lst = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < work.length; i++){
            if(!q.isEmpty() && q.peek() < work[i]){
                int size = q.size();
                lst.add(size);
                q.clear();
            }
            q.offer(work[i]);
        }

        if(!q.isEmpty()){
            lst.add(q.size());
            q.clear();
        }

        int[] answer = new int[lst.size()];

        for(int i = 0; i < lst.size(); i++){
            answer[i] = lst.get(i);
        }

        return answer;
    }
}
