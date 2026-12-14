import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        TreeMap<Integer, Integer> map = new TreeMap<>(); // 값 -> 개수

        for (String operation : operations) {
            String[] parts = operation.split(" ");
            String oper = parts[0];
            int number = Integer.parseInt(parts[1]);

            if (oper.equals("I")) {
                map.put(number, map.getOrDefault(number, 0) + 1);
            } else {
                if (map.isEmpty()) {
                    continue;
                }

                int key = (number == 1) ? map.lastKey() : map.firstKey();
                
                if (map.get(key) == 1) {
                    map.remove(key);
                } else {
                    map.put(key, map.get(key) - 1);
                }
            }
        }

        if (map.isEmpty()) {
            return new int[]{0, 0}; // 배열 생성 후 바로 초기화
        }
        
        return new int[]{map.lastKey(), map.firstKey()};
    }
}
