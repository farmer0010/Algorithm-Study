package Day178;

// 문자열로 구성된 리스트 strings와 정수 n이 주어졌을때
// 각 문자열의 인덱스 n번째 글자를 기준으로 정렬

// 인덱스 정해진 부분에서, 그떄는 사전순으로 정렬

import java.util.*;

class SortStringsMyWay {
    public String[] solution(String[] strings, int n) {

        ArrayList<String> list = new ArrayList<>();

        for(int i = 0; i < strings.length; i++){
            list.add(strings[i]);
        }

        list.sort((a,b) -> {
            if(a.charAt(n) == b.charAt(n)){
                return a.compareTo(b);
            }
            return a.charAt(n) - b.charAt(n);
        });

        String[] answer = new String[list.size()];

        int index = 0;
        for(String s : list){
            answer[index++] = s;
        }

        return answer;
    }
}
