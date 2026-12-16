package Day183;

// 의상

// 각 종류별로 최대 1가지 의상만 착용할 수 있고, 착용한 의상의
// 일부가 겹치더라도 다른 의상이 겹치지않거나, 혹은 의상을 추가로
// 더 착용한 경우에는 서로 다른 방법으로 옷을 착용한 것으로 계산

// 의상의 수 1 ~ 30개이니 계산을 해도 초과되지않고 얘를 어떤 식으로 해야할지 고민좀
// 해봐야할듯
// 안입는 경우도 생각 해야함
// 옷을 선택하지않는 경우를 1개씩 추가해서 계산하고 아예 안입는 경우는 제외해야하니 1을 뺴줌

import java.util.HashMap;

class Clothes {
    public int solution(String[][] clothes) {
        int answer = 1;
        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < clothes.length; i++){
            String c = clothes[i][1];

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(int n : map.values()){
            answer *= (n+1);
        }

        answer -= 1;

        return answer;
    }
}
