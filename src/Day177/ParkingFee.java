package Day177;

// 주차 요금 계산

// 주차장 요금표와, 출차기록이 주어지고
// 차량 별로 주차 요금을 계산하려고 함
// 차량이 입차된 후 출차 기록이 없다면 23:59에 출차된 것으로 간주 (마지막 작업)
// 누적 주차시간이 기본시간 이하라면 기본 요금을 청구
// 초과한 시간은 나누었을때 올림으로 처리
// 차량 번호가 작은 차부터 주차요금 청구

// map으로 차량 번호를 통해 관리해야하는데 하나로 처리될까 생각은 필요

import java.util.*;

class ParkingFee {
    public int[] solution(int[] fees, String[] records) {
        HashMap<String, Integer> inMap = new HashMap<>();
        TreeMap<String, Integer> totalMap = new TreeMap<>();

        for(int i = 0; i < records.length; i++){
            String[] fee = records[i].split(" ");
            String[] money = fee[0].split(":");

            int time = (60 * Integer.valueOf(money[0])) + Integer.valueOf(money[1]);
            String carNum = fee[1];
            String cmd = fee[2];

            if(cmd.equals("IN")){
                inMap.put(carNum, time);
            }
            else{
                int prev_time = inMap.get(carNum);
                int f_time = time - prev_time;

                inMap.remove(carNum);
                totalMap.put(carNum, totalMap.getOrDefault(carNum, 0) + f_time);
            }
        }

        for(Map.Entry<String, Integer> entry : inMap.entrySet()){
            String carNum = entry.getKey();
            int time = entry.getValue();
            int f_time = (23 * 60 + 59) - time;

            totalMap.put(carNum, totalMap.getOrDefault(carNum, 0) + f_time);
        }

        int[] answer = new int[totalMap.size()];

        int index = 0;
        for(int k : totalMap.values()){
            answer[index++] = fee_cal(k, fees);
        }

        return answer;
    }

    public int fee_cal(int time, int[] fees){
        int amount = 0;

        if(time <= fees[0]){
            amount = fees[1];
        }
        else{
            int h = (time - fees[0]) / fees[2];
            int m = (time - fees[0]) % fees[2];

            if(m > 0)
                h += 1;

            amount = fees[1] + (h * fees[3]);
        }

        return amount;
    }
}
