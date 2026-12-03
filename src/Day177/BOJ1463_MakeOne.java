package Day177;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class BOJ1463_MakeOne {
    static boolean[] visited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        visited = new boolean[N + 1];

        if(N == 1){
            System.out.println(0);
            return;
        }

        bfs_one(N, 0);
    }

    private static void bfs_one(int N, int count){
        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[]{N, count});
        visited[N] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int cur_N = cur[0];
            int cur_count = cur[1];

            int[] nexts = {
                    cur_N % 3 == 0 ? cur_N / 3 : -1,
                    cur_N % 2 == 0 ? cur_N / 2 : -1,
                    cur_N - 1
            };

            for(int next : nexts){
                if(next == 1){
                    System.out.println(cur_count + 1);
                    return;
                }

                if(next > 1 && !visited[next]){
                    visited[next] = true;
                    q.offer(new int[]{next, cur_count+1});
                }
            }
        }
    }

}
