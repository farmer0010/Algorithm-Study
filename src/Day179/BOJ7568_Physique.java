package Day179;

// 덩치

// 우리는 사람의 덩치를 키와 몸 무게 이 둑밧으로 등수를 메기려고함
// 키와 몸무게 둘 다 더커야지 덩치가 크다고 표현됨

// 이건 값을 받고 정렬하는 과정이 필요할 것같은데
// 그 와중에 순서는 유지해야되니 인덱스는 유지해야함
// 근데 크기 제한이 N < 50 인걸보면 단순 반복으로도
// 충분히 해결 가능하다는점을 인지하는정도

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ7568_Physique {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        int[][] peoples = new int[N][2];
        for (int i = 0; i < peoples.length; i++) {
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            peoples[i][0] = x;
            peoples[i][1] = y;
        }

        int[] ranks = new int[N];

        for (int i = 0; i < peoples.length; i++) {
            int rank = 1;

            for (int j = 0; j < peoples.length; j++) {
                if(peoples[i][0] < peoples[j][0] && peoples[i][1] < peoples[j][1]){
                    rank++;
                }
            }
            ranks[i] = rank;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < ranks.length; i++){
            if(i == ranks.length - 1){
                sb.append(ranks[i]);
            }
            else{
                sb.append(ranks[i]).append(" ");
            }
        }

        System.out.println(sb.toString());
    }
}
