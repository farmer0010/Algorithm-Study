package Day189;

// 카카오프렌즈 컬러링 북

// 그림의 난이도를 영역의 수로 잡음 (영역이란 상하좌우로 연결된 같은 색상의 공간)
// 그림의 몇개의 영역이 있는지와, 가장 큰 영역의 넓이를 계한하는 프로그램 작성
// 그림의 크기 m, n 그리고 m * n 크기 2차원 배열 picture

// 크기는 100 * 100 (다 돌려도 1만정도) -> bfs로 영역 갯수 세기와, 크기 세기 하면 해결될듯함

import java.util.*;

class KakaoColoringBook {
    int[] dx = {1,-1,0,0};
    int[] dy = {0,0,1,-1};
    boolean[][] visit;

    public int[] solution(int m, int n, int[][] picture) {
        int numberOfArea = 0;
        int maxSizeOfOneArea = 0;

        visit = new boolean[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(!visit[i][j] && picture[i][j] != 0){
                    int count = bfs(i, j, picture);
                    maxSizeOfOneArea = Math.max(maxSizeOfOneArea, count);
                    numberOfArea++;
                }
            }
        }

        int[] answer = new int[2];
        answer[0] = numberOfArea;
        answer[1] = maxSizeOfOneArea;
        return answer;
    }

    public int bfs(int x, int y, int[][] picture){
        Queue<int[]> q = new ArrayDeque<>();
        int count = 1;

        q.offer(new int[]{x, y});
        visit[x][y] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int curx = cur[0];
            int cury = cur[1];

            for(int i = 0; i < 4; i++){
                int nx = curx + dx[i];
                int ny = cury + dy[i];

                if((nx >= 0 && nx < picture.length) && (ny >= 0 && ny < picture[0].length)){
                    if(!visit[nx][ny] && picture[nx][ny] == picture[x][y] && picture[nx][ny] != 0){
                        q.offer(new int[]{nx, ny});
                        count++;
                        visit[nx][ny] = true;
                    }
                }
            }
        }
        return count;
    }
}
