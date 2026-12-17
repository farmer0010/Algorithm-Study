package Day184;

// 대충 만든 자판

// 하나의 키에 여러개의 문자가 할당될 수있음
// 키 하나에 여러 문자가 할당 된 경우 동일한 키를 연속해서 빠르게 누르면 할당된 순서대로
// 문자가 바뀜

// 키의 갯수는 1 ~ 100
// 이 휴대폰 자판을 이용해 특정 문자열을 작성할 떄 키를 최소 몇번 눌러야 그 문자열을
// 작성할 수 있는지 알아보고자 함

// keymap : 1번 키부터 차례대로 할당된 문자들이 순서대로 담김
// targets : 입력하려는 문자열이 담긴 문자열 배열

// 샌드박스
// map을 통해서 알파벳과 그 최소 인덱스를 관리해야할 것같은데
// map.put으로 넣을 떄 최소값 비교가 되나?

import java.util.HashMap;

class RoughKeypad {
    public int[] solution(String[] keymap, String[] targets) {
        int[] answer = new int[targets.length];

        HashMap<Character, Integer> key = new HashMap<>();

        for(int i = 0; i < keymap.length; i++){
            String s = keymap[i];

            for(int k = 0; k < s.length(); k++){
                Character ch = s.charAt(k);

                key.merge(ch, k+1 , Math::min);
            }
        }
        for(int i = 0; i < targets.length; i++){
            String s = targets[i];
            int cnt = 0;
            boolean flag = true;

            for(int k = 0; k < s.length(); k++){
                char ch = s.charAt(k);

                if(key.containsKey(ch)){
                    cnt += key.get(ch);
                }
                else{
                    flag = false;
                }
            }
            if(!flag){
                answer[i] = -1;
            }
            else{
                answer[i] = cnt;
            }
        }

        return answer;
    }
}
