package Day187;

// 한줄로 된 에디터 구현
// 커서가 위치할 수있는 곳은 L + 1 경우

// L: 커서를 왼쪽으로 한칸 옮김 (문장의 맨앞이면 무시)
// R: 커서를 오른쪽으로 한칸 옮김
// B : 커서 왼쪽에 있는 문자를 삭제함 (문장의 맨앞이면 무시)
// 삭제로 인해 커서가 한쪽 왼쪽으로 이동한것 처럼 보이지만
// 실제로 커서 오른쪽에 있던 문자는 그대로임
// P $ : $ 라는 문자를 커서 왼쪽에 추가

// 문자의 길이: 최대 10만 명령어 50만
// string 자체를 계속 수정할 수 없으니 스트링 빌더 형태에서 건드리는게
// 낫나 생각중 커서의 위치는 작성된 위치는 맨 마지막 + 1 위치에 있다고
// 생각하면됨 (초기 위치)

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1406_Editor {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String origin = br.readLine();
        int N = origin.length();

        int M = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < N; i++) {
            sb.append(origin.charAt(i));
        }

        int index = N;

        for(int i = 0; i < M; i++) {
            String cmd = br.readLine();

            if(cmd.equals("L")) {
                if(index == 0){
                    continue;
                }
                else{
                    index--;
                }
            }
            else if(cmd.equals("D")) {
                if(index == sb.length()) {
                    continue;
                }
                else {
                    index++;
                }
            }
            else if(cmd.equals("B")) {
                if(index == 0) {
                    continue;
                }
                else {
                    sb.deleteCharAt(index-1);
                    index--;
                }
            }
            else {
                StringTokenizer st = new StringTokenizer(cmd);

                String command = st.nextToken();
                String insert =  st.nextToken();

                sb.insert(index , insert);
                index++;
            }
        }
        System.out.println(sb);
    }
}
