package Day181;

// 신고 결과 받기
// id 리스트 배열의 길이는 1000

// 각 유저는 한번에 한명의 유저만 신고할 수 있음
// 신고 횟수의 제한은 없음 서로 다른 유저들을 계속해서 신고할 수 있음
// 한 유저를 여러번 신고 할 수 있지만 동일한 유저의 신고횟수는 1회로 처리 (HashMap으로 관리)
// k번이상 신고된 유저는 게시판 이용정지, 정지 사실을 메일로 발송


// + set으로 리스트 대신 효율적 조회 가능

import java.util.*;

class ReportResult {
    ArrayList<String> lst;
    public int[] solution(String[] id_list, String[] report, int k) {

        Map<String, ArrayList<String>> report_map = new HashMap<>();
        Map<String, Integer> count_map = new HashMap<>();
        HashSet<String> set = new HashSet<>();

        for(int i = 0; i < report.length; i++){
            set.add(report[i]);
        }

        for(String s : set){
            String mems[] = s.split(" ");

            String user = mems[0];
            String rep_user = mems[1];

            report_map.computeIfAbsent(user, u -> new ArrayList<>()).add(rep_user);
            count_map.put(rep_user, count_map.getOrDefault(rep_user, 0) + 1);
        }

        lst = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : count_map.entrySet()){
            if(entry.getValue() >= k){
                lst.add(entry.getKey());
            }
        }
        int[] answer = new int[id_list.length];

        HashMap<String, Integer> index_map = new HashMap<>();
        for(int i = 0; i < id_list.length; i++){
            index_map.put(id_list[i], i);
        }

        for(Map.Entry<String, ArrayList<String>> entry : report_map.entrySet()){
            int idx = index_map.get(entry.getKey());

            ArrayList<String> repli_lst = entry.getValue();
            int count = count_k(repli_lst);

            answer[idx] = count;
        }

        return answer;
    }

    public int count_k(ArrayList<String> repli_lst){
        int cnt = 0;

        for(int i = 0; i < lst.size(); i++){
            for(int j = 0; j < repli_lst.size(); j++){
                if(lst.get(i).equals(repli_lst.get(j))){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
