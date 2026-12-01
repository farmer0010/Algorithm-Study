package Day176;

// 한개의 회의실 있고 이를 사용하고자 하는 n개의 회의에 대하여
// 회의실 사용표를 만드려고함, 각 회의가 겹치지않게 하면서
// 회의실을 사용할 수있는 회의 최대 개수

// 한회의가 끝나는것과 동시에 다음 회의가 시작될수 있음
// 회의 시간과 끝나는 시간을 같을 수있음
// 이경우에는 시작하자마자 끝나느 것으로 처리

// 일단 배열로 만들어 정렬하는 과정이 필요할것같음

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ1931_MeetingRoom {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;

        long[][] scdule = new long[N][2];

        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());

            long start = Long.parseLong(st.nextToken());
            long end = Long.parseLong(st.nextToken());

            scdule[i][0] = start;
            scdule[i][1] = end;
        }

        Arrays.sort(scdule, (a,b)-> {
            if(Long.compare(a[1], b[1]) == 0){
                return Long.compare(a[0], b[0]);
            }
            return Long.compare(a[1], b[1]);
        });
        int answer = 0;

        Queue<long[]> q = new LinkedList<>();
        q.offer(scdule[0]);

        for(int i = 1; i < N; i++){
            if(!q.isEmpty() && q.peek()[1] > scdule[i][0]){
                continue;
            }
            else{
                q.poll();
                q.offer(scdule[i]);
                answer++;
            }
        }

        while(!q.isEmpty()){
            q.poll();
            answer ++;
        }

        System.out.println(answer);
    }
}
