package Day182;

// 듣도 보도 못하는 사람의 명단을 구하는 프로그램을 작성

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ1764_UnheardUnseen {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        TreeMap<String, Integer> map = new TreeMap<>();

        for(int i = 0; i < N; i++){
            String line = br.readLine();
            map.put(line, map.getOrDefault(line, 0) + 1);
        }

        for(int i = 0; i < M; i++){
            String line = br.readLine();
            map.put(line, map.getOrDefault(line, 0) + 1);
        }

        ArrayList<String> list = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(entry.getValue() > 1){
                list.add(entry.getKey());
            }
        }

        System.out.println(list.size());
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < list.size(); i++){
            if(i != list.size() -1){
                sb.append(list.get(i)).append("\n");
            }
            else{
                sb.append(list.get(i));
            }
        }
        System.out.print(sb.toString());
    }
}
