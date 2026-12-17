package Day184;

// AC
// 두가지 함수 존재 R(뒤집기), D(버리기)
// R은 배열의 있는 순서를 뒤집음, D는 첫번째 수를 버림
// 배열이 비어있는데 D를 사용하는 경우 에러 발생

// 첫째줄에 테스트 케이스 T가 최대 100 주어짐
// 첫째줄에는 수행할 함수 p가 주어짐
// 배열에 들어있는 갯수는 10만


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class BOJ5430_AC {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            String cmd = br.readLine();
            int cnt = Integer.parseInt(br.readLine());

            String arr_s =  br.readLine();

            ArrayDeque<Integer> q = new ArrayDeque<>();

            arr_s = arr_s.substring(1, arr_s.length()-1);
            String[] arr = arr_s.split(",");
            boolean flag = true;
            boolean rPlag = false;

            if(cnt > 0){
                for(int i = 0; i < arr.length; i++){
                    q.offer(Integer.parseInt(arr[i]));
                }
            }

            for(int k = 0; k < cmd.length(); k++){
                char ch = cmd.charAt(k);

                if(ch == 'R'){
                    rPlag = !rPlag;
                }
                else if(ch == 'D'){
                    if(q.isEmpty()){
                        flag = false;
                        break;
                    }

                    if(rPlag){
                        q.pollLast();
                    }
                    else{
                        q.pollFirst();
                    }
                }
            }

            StringBuilder sb = new StringBuilder();
            if(flag){
                sb.append("[");
                if(rPlag){
                    while(!q.isEmpty()){
                        sb.append(q.pollLast());
                        if(!q.isEmpty()){
                            sb.append(",");
                        }
                    }
                }
                else{
                    while(!q.isEmpty()){
                        sb.append(q.pollFirst());
                        if(!q.isEmpty()){
                            sb.append(",");
                        }
                    }
                }
                sb.append("]");
                System.out.println(sb.toString());
            }
            else{
                System.out.println("error");
            }
            }
        }
    }

