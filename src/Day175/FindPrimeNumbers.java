package Day175;

// 한자리 숫자가 적힌 종이 조각이 있음
// 흩어진 종이 조각을 붙여 소수를 몇개 만들어낼수 있는지

// 011, 11같은 중복의 수를 제거하기 위해 set에다가 넣긴해야 될 것같음

import java.util.*;

class FindPrimeNumbers {
    boolean[] isVisit;
    HashSet<Integer> set = new HashSet<>();
    public int solution(String numbers) {
        int answer = 0;

        char[] arr = new char[numbers.length()];
        isVisit = new boolean[arr.length];

        for(int i = 0; i < numbers.length(); i++){
            char ch = numbers.charAt(i);

            arr[i] = ch;
        }

        dfs_prime("", arr);

        return set.size();
    }

    public void dfs_prime(String s, char[] arr){

        if(!s.equals("") && isPrime(Integer.valueOf(s))){
            set.add(Integer.valueOf(s));
        }

        for(int i = 0; i < arr.length; i++){

            if(!isVisit[i]){
                isVisit[i] = true;
                dfs_prime(s + arr[i], arr);
                isVisit[i] = false;
            }
        }
    }

    public boolean isPrime(int n){
        if(n < 2)
            return false;

        for(int i = 2; i * i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}
