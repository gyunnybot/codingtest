import java.util.*;

class Solution {
    int answer = 0;
    boolean visited[] = new boolean[8];
    
    public int solution(int k, int[][] dungeons) {
        recur(0, k, dungeons);

        return answer;
    }
    
    void recur(int cnt, int k, int[][] dungeons) {
        answer = Math.max(answer, cnt);
            
        for (int i = 0; i < dungeons.length; i++) {
            if (visited[i] || k < dungeons[i][0]) {
                continue;
            }
            
            visited[i] = true;
            recur(cnt + 1, k - dungeons[i][1], dungeons);
            visited[i] = false;
        }
    }
}
