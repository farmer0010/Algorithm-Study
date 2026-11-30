package Day175;

// 나무의 개수와 필수로 챙겨야하는 나무의 길이 수를 지정하고
// 절단기를 높이 H를 지정해야함 그러면 h 이상의 부분만 잘라감
// H 길이를 챙겨갈수있는 최대값을 생각해야함

// 일단 최대의 길이부터 시작해서 줄여나가면 그게 나무를
// 잘랐을 때 최종 길이라고 생각함

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class BOJ2805_CuttingTrees {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer> list = new ArrayList<>();
        long lo = 0, hi = 0;
        long hMax = 0;

        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < N; i++){
            int cost = Integer.parseInt(st.nextToken());
            list.add(cost);
            hi = Math.max(hi, cost);
        }

        while(lo <= hi){
            long mid = (lo + hi) / 2;

            long total = 0;
            for(int i = 0; i < list.size(); i++){
                if(list.get(i) <= mid){
                    continue;
                }
                else{
                    total += (list.get(i) - mid);
                }
            }

            if(total >= M){
                hMax = mid;
                lo = mid + 1;
            }
            else{
                hi = mid - 1;
            }
        }

        System.out.println(hMax);
    }
}
