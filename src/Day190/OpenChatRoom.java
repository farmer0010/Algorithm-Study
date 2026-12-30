package Day190;

// 오픈 채팅방

// 본래의 닉네임이 아닌 가상의 닉네임을 사용하여 채팅방에 들어 갈 수있음
// 채팅방에서 닉네임을 변경하는 방법은 두가지

// 채팅방을 나간 후, 새로운 닉네임으로 다시 들어간다.
// 채팅방에서 닉네임을 변경한다.

// -> 닉네임 1이 나간후 prodo라는 닉네임으로 들어올 경우
// 기존 채팅방에 남아있던 muzi도 prodo로 변경됨 (채팅에는 중복 닉네임을 허용)
// record는 1 ~ 10만 이하 (이름이 바뀌어도 유지되는 것은 uid)
// uid와 이름을 통해 유지되어야하는데 결국 change이거나 새로운 id로 들어온다면 덮어 씌우게
// 하고 최종 출력은 그 값으로 뽑아낸다.
// 계산 20만 for문 두번

import java.util.HashMap;
import java.util.ArrayList;

class OpenChatRoom {
    public String[] solution(String[] record) {
        HashMap<String, String> map = new HashMap<>();

        for(int i = 0; i < record.length; i++){
            String[] s = record[i].split(" ");

            String cmd = s[0];

            if(cmd.equals("Leave")){
                String id = s[1];
            }
            else if(cmd.equals("Enter")){
                String id = s[1];
                String name = s[2];

                map.put(id, name);
            }
            else{
                String id = s[1];
                String name = s[2];

                map.put(id, name);
            }
        }

        ArrayList<String> lst = new ArrayList<>();

        for(int i = 0; i < record.length; i++){
            String[] s = record[i].split(" ");

            String cmd = s[0];

            if(cmd.equals("Enter")){
                String id = s[1];
                String name = map.get(id);

                lst.add(name + "님이 들어왔습니다.");
            }
            else if(cmd.equals("Leave")){
                String id = s[1];
                String name = map.get(id);

                lst.add(name + "님이 나갔습니다.");
            }
        }

        String[] answer = new String[lst.size()];

        int index = 0;
        for(String s : lst){
            answer[index++] = s;
        }

        return answer;
    }
}
