package Day188;

// 스트리밍 사이트에서 장르별로 가장 많이 재생된 노래를 두개씩 모아
// 베스트 앨범을 출시하려고함

// 노래를 수록하는 기준
// 1. 속한 노래가 많이 재생된 장르
// 2. 장르 내에서 많이 재생된 노래를 수록
// 3. 재생 횟수가 같은 노래중에서 고유번호가 낮은 노래를 먼저

// 베스트 앨범에 들어갈 노래의 고유번호를 순서대로 리턴
// 이중 for문으로 풀면서 1억개, 보통 1초에 1억번 생각하면 되니 시간초과 유의
// hashmap을 활용하여 문제를 해결해야할 것같은데 그 부분에 대하여 고민해봐야할듯

import java.util.*;

class BestAlbum {
    class Music implements Comparable<Music>{
        int index;
        int play;

        public Music (int index, int play){
            this.index = index;
            this.play = play;
        }

        @Override
        public int compareTo(Music o){
            if(o.play == this.play){
                return this.index - o.index;
            }
            return o.play - this.play;
        }
    }
    public int[] solution(String[] genres, int[] plays) {

        HashMap<String, Integer> genre_map = new HashMap<>();
        for(int i = 0; i < genres.length; i++){
            genre_map.put(genres[i], genre_map.getOrDefault(genres[i], 0) + plays[i]);
        }

        HashMap<String, ArrayList<Music>> main_map = new HashMap<>();
        for(int i = 0; i < genres.length; i++){
            main_map.computeIfAbsent(genres[i], k->new ArrayList<>()).add(new Music(i, plays[i]));
        }

        List<String> keys = new ArrayList<>(genre_map.keySet());
        keys.sort((a,b)-> genre_map.get(b) - genre_map.get(a));

        ArrayList<Integer> lst = new ArrayList<>();

        for(int i = 0; i < main_map.size(); i++){
            ArrayList<Music> mc = main_map.get(keys.get(i));
            Collections.sort(mc);

            if(mc.size() < 2){
                lst.add(mc.get(0).index);
            }
            else{
                for(int k = 0; k < 2; k++){
                    lst.add(mc.get(k).index);
                }
            }
        }

        int[] answer = new int[lst.size()];

        int index = 0;
        for(int ans : lst){
            answer[index++] = ans;
        }

        return answer;
    }
}
