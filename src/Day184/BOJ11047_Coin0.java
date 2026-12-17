package Day184;

// 동전의 종류가 N
// 동전을 적절히 사용해서 그 가치의 합을 만드려고하는데
// 최소의 개수만 사용

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class BOJ11047_Coin0 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        ArrayList<Integer> list = new ArrayList();

        for (int i = 0; i < N; i++) {
            int coin = Integer.parseInt(br.readLine());

            list.add(coin);
        }

        Collections.sort(list, Collections.reverseOrder());

        int count  = 0;
        int index = 0;
        while (index < list.size() && K > 0) {
            if(K / list.get(index) > 0) {
                count += (K / list.get(index));
                K = (K % list.get(index));
            }
            index++;
        }

        System.out.println(count);
    }
}
