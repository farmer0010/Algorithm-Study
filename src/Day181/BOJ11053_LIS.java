package Day181;

// 수열 A가 주어졌을때 가장 긴 증가하는 부분의 수열
// 들어온 순서로 해서 set 사이즈 구하면 가장 그게 큰거 아닌가?
// 라 생각 수열 a의 크기는 1000임
// 근데 역순으로 5, 4 ,3 , 2, 1되면 도 그건 안되니
// 봐가면서 넣어야할것같은데

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class BOJ11053_LIS {
    public static void main(String[] args) throws IOException {
        TreeSet<Integer> treeSet = new TreeSet<>();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            int K = Integer.parseInt(st.nextToken());

            Integer target = treeSet.ceiling(K);

            if(target != null){
                treeSet.remove(target);
            }
            treeSet.add(K);
        }

        System.out.println(treeSet.size());
    }
}
