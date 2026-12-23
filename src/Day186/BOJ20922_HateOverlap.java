package Day186;

// 수열에서 같은 원소가 여러개 들어있는 수열을 싫어함
// 같은 원소가 K개 이하로 들어있는 최장 연속 부분 수열의
// 길이를 구하려고

// 10만 이하의 양의 정수로 이루어진 길이 N인 수열이 주어짐
// 같은 정수를 K개 이하로 포함한 최장 연속 부분 수열 길이를 구해라
// 20만을 이중 포문으로 돌리며 확인하기엔 쉽지않음 (불가능)
// 투포인터와 슬라이딩 윈도우 방식을 통해 도출 하면 한번의
// for 문만 도니 시간안에 처리 가능하지않을까 생각

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class BOJ20922_HateOverlap {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int max = 0;

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for(int right = 0; right < arr.length; right++){
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            while(map.get(arr[right]) > K){
                int left_n = arr[left];
                map.put(left_n, map.get(left_n) - 1);
                if(map.get(left_n) == 0){
                    map.remove(left_n);
                }
                left++;
            }

            int max_len = right - left + 1;

            if(max_len > max){
                max = max_len;
            }
        }

        System.out.println(max);

    }
}
