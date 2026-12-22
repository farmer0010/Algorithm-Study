package Day185;

// 암호 만들기
// 보안 시스템은 암호로 동작하게 되어있는 시스템이며
// 암호의 조건
// 서로 다른 L개의 알파벳 소문자로 구성되고
// 최소 1개의 모음과, 최소 두개의 자음으로 구성되어있는지 검사 필요
// 암호를 이루는 알파벳 (정렬된 식)
// C개의 문자들이 주어질떄 가능성 있는 암호들을 파악해야함

// 첫째줄에는 두 정수 L, C가 주어짐
// 다음주에는 c개의 문자들이 공백으로 구분되어 주어짐

// 샌드박스
// 1. 알파벳 순서대로 정렬
// 2. dfs를 통해 4자리가 되면 list에 넣어주되,
// is_check라는 함수를 만들어 얘네가 위에 조건에
// 해당하는지 확인후 넣어 줌
// 2 - 1 (모든 조건을 파악하고 계산하며 넣어주는게 더 시간이 늘꺼라 판단함)

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ1759_MakePassword {
    static ArrayList<String> list;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int L =  Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        char[] alphabet = new char[C];
        list = new ArrayList<>();
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < C; i++) {
            alphabet[i] = st.nextToken().charAt(0);
        }
        Arrays.sort(alphabet);

        dfs_alpha("", 0,0, alphabet, L);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if(i != list.size()-1){
                sb.append(list.get(i)).append("\n");
            }
            else{
                sb.append(list.get(i));
            }
        }

        System.out.print(sb);
    }

    public static void dfs_alpha(String s, int index, int depth, char[] alphabet, int L) {
        if (depth == L) {
            if(is_Check(s)){
                list.add(s);
            }
            return;
        }
        for (int i = index; i < alphabet.length; i++) {
            dfs_alpha(s + alphabet[i], i + 1, depth + 1, alphabet, L);
        }
    }

    public static boolean is_Check(String s) {
        char[] check = {'a', 'e', 'i', 'o', 'u'};
        int c_cnt = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < check.length; j++) {
                if (s.charAt(i) == check[j]) {
                    c_cnt++;
                    break;
                }
            }
        }

        if(c_cnt >= 1 && s.length() -  c_cnt >= 2){
            return true;
        }
        return false;
    }
}
