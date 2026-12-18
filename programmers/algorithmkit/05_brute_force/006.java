import java.util.*;

class Solution {
    List<Integer>[] adj;

    public int solution(int n, int[][] wires) {
        adj = new ArrayList[n + 1];
        
        // init
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        // tree setting
        for (int[] w : wires) {
            adj[w[0]].add(w[1]);
            adj[w[1]].add(w[0]);
        }

        int answer = n;
        
        for (int[] w : wires) {
            // w[0]-w[1] 전선을 끊었다고 가정하고, w[0] 쪽 노드 수를 센다
            int cnt = dfs(w[0], w[1]);
            
            answer = Math.min(answer, Math.abs(n - 2 * cnt));
        }
        
        return answer;
    }

    // cur에서 출발해, 직전 노드(parent)로는 되돌아가지 않으며 노드 수를 센다
    int dfs(int cur, int parent) {
        int count = 1;
        
        for (int next : adj[cur]) {
            if (next == parent) {
                continue;
            }
            
            count += dfs(next, cur);
        }
        
        return count;
    }
}
