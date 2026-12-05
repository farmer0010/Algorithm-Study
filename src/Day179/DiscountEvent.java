package Day179;

// 일정한 금액시 10일동안 회원 자격 부여
// 회원을 대상으로 매일 한가지 제품을 할인 , 할인하는 제품은 하루에 하나씩만 구매가능
// 자신이 원하는 제품과 수량이 할인 하는 날짜 10일 연속으로 일치하는 날 회원 가입하려고함

// 원하는 제품을 나타내는 문자열 배열 want
// 원하는 제품의 수량을 나타내는 정수 배열 number
// xyz에서 할인하는 제품 discount

// 회원 등록시 원하는 제품을 모두 할인 받을 수있는 최대 날짜의 수를 리턴
// 가능한 날이 없으면 0 리턴

// 크기 want 10, discount 100,000 이면 모두 비교하며 세기는 애매
// Map을 통해서 비교할 것인데 이동하면서 맞지않으면 중도에 빼는게 가능한가는 모르겠어서
// 구현 해봐야할 예정

import java.util.*;

class DiscountEvent {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;

        HashMap<String, Integer> ori_map = new HashMap<>();

        for(int i = 0; i < number.length; i++){
            ori_map.put(want[i], number[i]);
        }

        for(int i = 0; i <= discount.length - 10; i++){
            HashMap<String, Integer> repli_map = new HashMap<>();
            for(int j = 0; j < 10; j++){
                repli_map.put(discount[i+j], repli_map.getOrDefault(discount[i+j], 0) +1);
            }

            if(ori_map.equals(repli_map)){
                answer++;
            }
        }

        return answer;
    }
}
