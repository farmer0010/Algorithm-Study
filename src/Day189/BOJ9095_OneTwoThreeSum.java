package Day189;

// 정수 n이 주어지면, 이 1,2,3을 가지고 합으로 나타내는 방법의 수
// n은 양수이며 11보다 작음
// 입력크기 3 (3 ^ 10)정도 면 충분히 dfs 계산 처리가능

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;

public class BOJ9095_OneTwoThreeSum {
    static LinkedHashMap<Integer, Integer> map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        map = new LinkedHashMap<>();

        for (int i = 0; i < T; i++) {
            int n = Integer.parseInt(br.readLine());

            dfs(0, n);
        }

        StringBuilder sb = new StringBuilder();

        int idx = 0;
        int size = map.size() - 1;

        for(int n : map.values()){
            if(idx != size){
                sb.append(n).append("\n");
            }
            else{
                sb.append(n);
            }
            idx++;
        }

        System.out.print(sb);
    }

    public static void dfs(int sum, int target){
        if(sum == target){
            map.put(sum, map.getOrDefault(sum, 0) + 1);
            return;
        }
        if(sum > target){
            return;
        }

        dfs(sum + 1, target);
        dfs(sum + 2, target);
        dfs(sum + 3, target);
    }
}
