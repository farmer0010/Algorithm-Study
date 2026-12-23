package Day186;

// 게임 맵 최단거리
// 2차원 배열을 시작점 부터 끝점으로 도니
// 100 * 100 크기?

// 시작점 0,0 도착점 n-1, m-1
// 동 서 남 북 방향으로 이동하여 최단거리 도출
// map : 0은 벽이 있는 자리 , 1은 벽이 없는자리

// bfs와 dfs 둘다 가능하지만 bfs가 최단거리 측면에서 좀 더 효율적

import java.util.Queue;
import java.util.LinkedList;

class GameMapShortestPath {
    static int[] dx = {1,-1,0,0};
    static int[] dy = {0,0,1,-1};
    boolean[][] visit;

    public int solution(int[][] maps) {
        int answer = 0;
        int n = maps.length;
        int m = maps[0].length;

        visit = new boolean[n][m];

        answer = bfs_game(0,0,maps);

        return answer;
    }

    public int bfs_game(int x, int y, int[][] maps){
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{x, y, 1});
        visit[x][y] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int cur_x = cur[0];
            int cur_y = cur[1];
            int count = cur[2];

            if(cur_x == maps.length -1 && cur_y == maps[0].length - 1){
                return count;
            }

            for(int i = 0; i < 4; i++){
                int next_x = cur_x + dx[i];
                int next_y = cur_y + dy[i];

                if((next_x >= 0 && next_x < maps.length) && (next_y >= 0 && next_y < maps[0].length)){
                    if(!visit[next_x][next_y] && maps[next_x][next_y] != 0){
                        q.offer(new int[]{next_x, next_y, count + 1});
                        visit[next_x][next_y] = true;
                    }
                }
            }
        }
        return -1;
    }
}
