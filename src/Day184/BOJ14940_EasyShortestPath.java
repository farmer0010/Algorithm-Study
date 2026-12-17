package Day184;

// 정석 bfs지만, 1000 ^ 1000 이니 무조건 시간 초과
// dist 형태로 바꿔서 시작점에서 점점 늘리는 방식으로 전환

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class BOJ14940_EasyShortestPath {
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static int dist[][];
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n =  Integer.parseInt(st.nextToken());
        int m =  Integer.parseInt(st.nextToken());

        int[][] map = new int[n][m];
        dist = new int[n][m];
        StringBuilder sb = new StringBuilder();

        int startX =0, startY = 0;

        for(int i=0;i<n;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<m;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==2){
                    startX = i;
                    startY = j;
                }
            }
        }

        bfs_count(startX, startY, map);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(map[i][j]==1 && dist[i][j]==0){
                    sb.append(-1);
                }
                else{
                    sb.append(dist[i][j]);
                }
                if(j != m-1)
                    sb.append(" ");
            }
            sb.append('\n');
        }

        System.out.println(sb.toString());
    }
    public static void bfs_count(int x, int y, int[][] map){
        boolean[][] visited = new boolean[map.length][map[0].length];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{x,y});
        visited[x][y] = true;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int currX = curr[0];
            int currY = curr[1];

            for(int i=0;i<4;i++){
                int nextX = currX + dx[i];
                int nextY = currY + dy[i];

                if((nextX >= 0 && nextX < map.length) && (nextY >= 0 && nextY < map[0].length)){
                    if(!visited[nextX][nextY] && map[nextX][nextY] != 0){
                        visited[nextX][nextY] = true;
                        dist[nextX][nextY] = dist[currX][currY] + 1;
                        q.offer(new int[]{nextX,nextY});
                    }
                }
            }
        }
    }
}
