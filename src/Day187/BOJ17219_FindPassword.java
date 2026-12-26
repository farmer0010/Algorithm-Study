package Day187;

// 비밀번호 찾기
// 메모장에 사이트 주소와 비밀번호 저장
// 메모장에서 비밀 번호를 찾아주는 프로그램을 만듬

// 입력 (10만 * 10만)
// 첫째줄에 저장된 사이트 주소의 수 N, 비밀번호를 찾으려는 사이트 주소의 수 M
// 두번째 줄 N개의 줄에 걸쳐 사이트 주소와 비밀번호가 공백으로 주어짐

// N + 2줄부터 M개의 줄에 걸려 비밀번호를 찾으려나 사이트 주소가 입력
// 그것에 맞게 값 출력

// 해시맵을 통해 저 관리하는 맵을 저장하고 나머지 M개를 조회하면서 출력

import java.io.*;
import java.util.HashMap;
import java.util.StringTokenizer;

public class BOJ17219_FindPassword {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        HashMap<String, String> login = new HashMap<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            String email = st.nextToken();
            String password = st.nextToken();

            login.put(email, password);
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < M; i++){
            String search = br.readLine();

            if(login.containsKey(search)){
                if( i != M - 1){
                    sb.append(login.get(search)).append("\n");
                }
                else{
                    sb.append(login.get(search));
                }
            }
        }

        System.out.print(sb.toString());
    }
}
