package Day189;

// 첫째 줄에는 2차원 세계 세로 길이 H와 2차원 세계의
// 가로 길이 W가 주어진다
// 블록 내부의 빈 공간이 생길 수 없고
// 2차원 세계의 바닥은 항상 막혀있다고 가정한

// 크기 500 (대충 50만 언저리)
// 빗물이 고이는 경우와 빗물이 고이지않는 경우를
// 갈라야할 것같은데 -> 빗물이 고이는 경우는 그 줄에 벽이
// 양옆으로 있는 경우에만 이 빗물 구조가 막힘


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ14719_RainWater {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int H  = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());

        int[][] map = new int[H][W];

        int[] map_wall = new int[W];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < W; i++){
            map_wall[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = 0; i < W; i++){
            int wall = map_wall[i];
            for(int j = H -1 ; j >= (H - wall); j--){
                map[j][i] = 1;
            }
        }
        long answer = 0;

        for(int x = 0; x <= H -1; x++){
            int startY = -1;
            int endY = -1;

            for(int y = 0; y <= W -1; y++){
                if(map[x][y] == 1){
                    if(startY == -1){
                        startY = y;
                    }
                    endY = y;
                }

                if(startY == endY){
                    continue;
                }

                if(startY != -1 && endY != -1){
                    answer += (endY - startY -1);
                    startY = endY;
                    endY = -1;
                }
            }
        }

        System.out.println(answer);

    }
}
