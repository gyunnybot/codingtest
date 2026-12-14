# 다이나믹 프로그래밍

재귀 방식으로 구현했는데 시간복잡도가 걸릴 때, 배열에 이전 상태의 값을 저장해서 반복 연산없이 O(1)로 이전 값을 가져오는 발상

완전 탐색>재귀>DP 순으로 접근한다. 입력값을 보고 시간복잡도 계산하기

1. 일단 recur로 작성했는데
2. 시간 복잡도 통과 불가능? recur에서 dp[] 배열을 통해 값 저장해야겠다
3. 어려운 dp의 경우 2번 과정 사이에 탑다운 / 바텀업 방식을 선택 후 진행

<br>

### 쉬운 dp (무조건 바텀업)
1. 문제를 분석해서 점화식을 도출하자. 경험 상 dp[1], dp[2], dp[3]을 노가다로 구한 후 이들 간의 관계를 살펴보면 규칙을 발견하게 되고, 이를 점화식으로 표현하면 된다(자동으로 바텀업 방식이 된다).
2. 점화식을 기반으로 dp 테이블 내 값을 채운다. 이후 특정 n에 대한 dp를 반환한다.

<br>

### 어려운 dp
탑다운 or 바텀업 선택이 필요하다. 문제를 읽고 흐름 상 괜찮은 것 선택

노가다가 보이면 바텀업을 기본으로 잡고, 재귀를 하다 막혔다면 dp 배열을 추가해 탑다운으로 구현한다.

어떤 dp든 두 가지 방식 모두 사용 가능하다. 문제를 읽고 먼저 떠오르는 방식 선택의 차이

<br>

- BOJ 14501 퇴사 : 날짜가 인덱스를 결정한다.<br><br>
    순수 recursive
    ```java
    import java.util.*;
    import java.io.*;

    public class Main {
        static int n;
        static int[] t = new int[16];
        static int[] p = new int[16];
        static int ret = Integer.MIN_VALUE;

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            n = cs.nextInt();

            for (int i = 0; i < n; i++) {
                t[i] = cs.nextInt();
                p[i] = cs.nextInt();
            }

            recur(0, 0);

            System.out.println(ret);
        }

        static void recur(int day, int pay) {
            if (day > n) {
                return;
            }

            if (day == n) {
                ret = Math.max(ret, pay);
                return;
            }

            recur(day + t[day], pay + p[day]);
            recur(day + 1, pay);
        }

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            int nextInt() throws IOException {
                String s = next();

                return Integer.parseInt(s);
            }
        }
    }
    ```

    <br>recur + dp 배열에 값 저장 (탑다운 방식)
    ```java
    import java.util.*;
    import java.io.*;

    public class Main {
        static int n;
        static int[] t = new int[16];
        static int[] p = new int[16];
        static int[] dp = new int[16];

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            n = cs.nextInt();

            for (int i = 0; i < n; i++) {
                t[i] = cs.nextInt();
                p[i] = cs.nextInt();
            }

            // 상담이 무보수라면 방문해도 0이다. recur에서 구별을 위해 DP 배열을 -1로 초기화
            Arrays.fill(dp, -1);

            System.out.println(recur(0));
        }

        static int recur(int day) {
            // 퇴사일을 넘어가면 선택 불가능하므로 매우 작은 값을 반환해 패널티
            if (day > n) {
                return Integer.MIN_VALUE;
            }

            if (day == n) {
                return 0;
            }

            // 이미 계산된 값이 있다면 결과 반환 (메모이제이션)
            if (dp[day] != -1) {
                return dp[day];
            }

            // 1. 현재 날짜 상담 선택: recur(day + t[day]) + p[day]
            // 2. 현재 날짜 상담 건너뜀: recur(day + 1)
            dp[day] = Math.max(recur(day + t[day]) + p[day], recur(day + 1));

            return dp[day];
        }

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            int nextInt() throws IOException {
                String s = next();

                return Integer.parseInt(s);
            }
        }
    }
    ```

    <br>순수 dp. 바텀업 방식 적용
    ```java
    import java.util.*;
    import java.io.*;

    public class Main {
        static int n;
        static int[] t = new int[16];
        static int[] p = new int[16];
        static int[] dp = new int[16];

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            n = cs.nextInt();
            
            for (int i = 0; i < n; i++) {
                t[i] = cs.nextInt();
                p[i] = cs.nextInt();
            }

            // 바텀업은 "이 칸이 계산되었는지"를 확인할 필요가 없으므로, -1 초기화 불필요
            for (int idx = n - 1; idx >= 0; idx--) {
                // 1. 우선 해당 날짜에 상담을 하지 않는 경우로 가정 후, 다음날(idx + 1)의 값과 비교
                dp[idx] = Math.max(dp[idx], dp[idx + 1]);

                // 2. 해당 날짜에 상담이 가능한 경우, 상담이 끝나는 날(idx + t[idx])과 현재 날짜에서의 dp값 비교
                if (idx + t[idx] <= n) {
                    dp[idx] = Math.max(dp[idx], dp[idx + t[idx]] + p[idx]);
                }
            }

            System.out.println(dp[0]);
        }

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            int nextInt() throws IOException {
                String s = next();

                return Integer.parseInt(s);
            }
        }
    }
    ```
<br><br>

- BOJ 12865 평범한 배낭 : DP 작성시 신경 쓸 변수 생각하기<br><br>
    recursive + dp 탑다운 방식. 순수 recursive는 시간복잡도 초과
    ```java
    import java.util.*;
    import java.io.*;

    public class Main {
        static int n, k;
        static int[] w = new int[101];
        static int[] v = new int[101];
        static int[][] dp = new int[101][100001];
        static int ret = Integer.MIN_VALUE;

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            n = cs.nextInt();
            k = cs.nextInt();

            for (int i = 0; i < n; i++) {
                w[i] = cs.nextInt();
                v[i] = cs.nextInt();
            }

            for (int i = 0; i < 101; i++) {
                Arrays.fill(dp[i], -1); // 가치가 0일 수 있음. 구별을 위해 -1로 초기화
            }

            System.out.println(recur(0, 0));
        }

        static int recur(int idx, int weight) {
            if (weight > k) {
                return Integer.MIN_VALUE; // 패널티
            }

            if (idx == n) { // n - 1에서 weight > k이라면 idx로 return 0 우선 반환 시 오류. 후순위 조건으로 배치
                return 0;
            }

            if (dp[idx][weight] != -1) {
                return dp[idx][weight];
            }

            dp[idx][weight] = Math.max(recur(idx + 1, weight + w[idx]) + v[idx], recur(idx + 1, weight));

            return dp[idx][weight];
        }

        /* 시간 초과 발생 코드: 순수 재귀
        static void recur(int idx, int weight, int value) {
            if (weight > k) return;

            if (idx == n) {
                ret = Math.max(ret, value);
                return;
            }

            recur(idx + 1, weight + w[idx], value + v[idx]); // 현재 물건을 넣는 경우
            recur(idx + 1, weight, value); // 현재 물건을 넣지 않는 경우
        }
        */

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            int nextInt() throws IOException {
                String s = next();

                return Integer.parseInt(s);
            }
        }
    }
    ```

    <br>바텀업
    ```java
    import java.util.*;
    import java.io.*;

    public class Main {
        static int n, k;
        static int[] w = new int[101];
        static int[] v = new int[101];
        static int[][] dp = new int[101][100001];

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            n = cs.nextInt();
            k = cs.nextInt();

            for (int i = 0; i < n; i++) {
                w[i] = cs.nextInt();
                v[i] = cs.nextInt();
            }

            for (int idx = n - 1; idx >= 0; idx--) {
                for (int weight = k; weight >= 0; weight--) {
                    // 1. 우선 해당 idx에서 보석을 수집하지 않는다고 가정 후, dp[idx + 1]의 값과 비교
                    dp[idx][weight] = Math.max(dp[idx][weight], dp[idx + 1][weight]);

                    // 2. 무게를 버틸 수 있어 수집할 수 있다면, 수집 완료한 dp[idx + 1][weight + w[idx]] + v[idx]값과 현재 dp[idx]값 비교
                    if (weight + w[idx] <= k) {
                        dp[idx][weight] = Math.max(dp[idx][weight], dp[idx + 1][weight + w[idx]] + v[idx]);
                    }
                }
            }

            System.out.println(dp[0][0]);
        }

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            int nextInt() throws IOException {
                String s = next();

                return Integer.parseInt(s);
            }
        }
    }
    ```
<br><br>

- BOJ 2240 자두나무 : boolean까지 생각하는 3차원 DP
    ```java
    import java.io.BufferedReader;
    import java.io.IOException;
    import java.io.InputStreamReader;
    import java.util.StringTokenizer;

    public class Main {
        static int t, w;
        static int[] a = new int[1001];
        static int[][][] dp = new int[1001][31][2];

        public static void main(String[] args) throws IOException {
            CustomScanner cs = new CustomScanner();

            t = cs.nextInt();
            w = cs.nextInt();

            for (int i = 0; i < t; i++) {
                a[i] = cs.nextInt();
            }

            // 시간, 이동 횟수, 서있는 나무 위치
            for (int idx = t - 1; idx >= 0; idx--) {
                for (int cnt = w; cnt >= 0; cnt--) {
                    for (int tree = 0; tree < 2; tree++) {
                        dp[idx][cnt][tree] = Math.max(dp[idx][cnt][tree], dp[idx + 1][cnt][tree]);

                        if (cnt >= 1) {
                            dp[idx][cnt][tree] = Math.max(dp[idx][cnt][tree], dp[idx + 1][cnt - 1][tree ^ 1]);
                        }

                        dp[idx][cnt][tree] += (tree == a[idx] - 1 ? 1 : 0);
                    }
                }
            }

            System.out.println(Math.max(dp[0][w][0], dp[0][w - 1][1]));
        }

        static class CustomScanner {
            private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            private StringTokenizer st;

            String next() throws IOException {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();

                    if (line.isEmpty()) {
                        continue;
                    }

                    st = new StringTokenizer(line);
                }

                return st.nextToken();
            }

            Integer nextInt() throws IOException {
                String line = next();

                return Integer.parseInt(line);
            }
        }
    }
    ```