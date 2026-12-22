package Day185;

// 보석 쇼핑

// 매장 진열대의 특정 범위 문건들을 모두 구매함
// 조건 : 진열된 모든 보석을 적어도 1개 이상 포함하는 가장 짧은 구간을 찾아서 구매

// 진열된 보석의 개수와 갯수를 매치하려면 일단 set을 통해 그 갯수 파악 하고
// 그것과 비교하여, 처리하면 됨
// 근데 gems 배열이 10만이니 매번 그걸 돌릴수는 없고, 양 방향에서 범위를 잡아줘야
// 정확성 테스트에서 통과가 가능할듯 함

import java.util.HashSet;
import java.util.HashMap;

class GemShopping {
    public int[] solution(String[] gems) {
        int[] answer = new int[2];
        HashSet<String> set = new HashSet<>();

        for(String gem : gems){
            set.add(gem);
        }

        int len = set.size();

        int left = 0;
        HashMap<String, Integer> gem_map = new HashMap<>();
        int min = Integer.MAX_VALUE;

        for(int right = 0; right < gems.length; right++){
            gem_map.put(gems[right], gem_map.getOrDefault(gems[right], 0) + 1);

            while(gem_map.size() == len){
                int minLen = right - left + 1;
                if(min > minLen){
                    min = minLen;
                    answer[0] = left + 1;
                    answer[1] = right + 1;
                }

                String gem = gems[left];
                gem_map.put(gems[left], gem_map.get(gems[left]) -1);
                if(gem_map.get(gems[left]) == 0){
                    gem_map.remove(gems[left]);
                }
                left++;
            }
        }



        return answer;
    }
}
