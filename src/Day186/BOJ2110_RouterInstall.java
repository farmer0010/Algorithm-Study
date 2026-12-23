package Day186;

// 공유기 설치

// 집 N개가 수직선 위에 있고 각각의 집 좌표는 x1 ~ xn
// 와이파이를 어디서나 사용하기 위해 공유기 C개를 설치하려고함
// 한집에는 공유기 하나만 설치 가능, 가장 인접한 두 공유기 사이의
// 거리를 가능한 크게 설치하려고함

// 고민 처음엔 매번 최선의 선택을 하는 그리디 생각
// 하지만 후자로 갈수록 그 최선의 선택이 최악의 거리로 이뤄가겠다 판단
// dfs는 주어진 입력값의 크기를 보면 불가능
// 이러한 유형에서는 어떻게 해야할까 고민중
// 처음엔 중간 값을 기준으로 쪼개야되나 생각, 하지만 예제에서는 3개지만
// 추후에 몇개일지 모르니 중간 값으로 또 이동 시키며 선별하기 어려움

// 샌드박스 : 이분 탐색을 통해 가능한 값을 최대한 키워보는게 목표

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ2110_RouterInstall {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            int n = Integer.parseInt(br.readLine());
            arr[i] = n;
        }

        Arrays.sort(arr);

        int left = 0;
        int right = arr[arr.length - 1];
        int max_d = 0;

        while (left <= right) {
            int mid = (left + right) / 2;

            if(d_count(mid, arr, C)){
                if(max_d < mid){
                    max_d = mid;
                }
                left = mid + 1;
            }
            else{
                right = mid -1;
            }
        }
        System.out.println(max_d);
    }

     static public boolean d_count(int d, int[] arr, int C) {
        int last = arr[0];
        int count = 1;

        for (int i = 1; i < arr.length; i++) {
            if(arr[i] - last >= d){
                last = arr[i];
                count++;
            }

            if(count >= C){
                return true;
            }
        }
        return false;
    }
}
