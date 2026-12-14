# 코테 기본 이론

### BOJ, 구름 환경에서 빠른 I/O를 위한 CustomScanner
BOJ, 구름 환경에서 코테를 본다면 보고 들어가기

```java
static class CustomScanner {
    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private StringTokenizer st; // 읽어 온 한 줄을 공백 기준으로 잘라 토큰(단어) 하나씩 꺼냄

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
```

<br>

문자를 하나씩 받아야 할 때에는 next()를 통해 일단 문자열 형태로 받은 후 s.charAt(0)을 사용해 Character 타입으로 다시 저장

```java
String s = new String("hello");
Character c = s.charAt(0);

System.out.println(c); // h
```

<br>

프로그래머스 환경은 값을 입력받을 필요가 없으므로 CustomScanner 정의 불필요

<br>

### 배열, 자료구조 정리
- 배열

    입력으로 주어지는 배열이 일반 배열 []이라면 따라가는게 편한 듯? [a][b] 따위로 쉽게 접근할 수 있다.

    그러나, 재귀나 백트래킹처럼 원소를 뒤에서 추가, 삭제하는 상황이 빈번한 경우에는 컬랙션 배열인 ArrayList를 기본으로 한다.
    
    배열은 위처럼 선택이고, 나머지 자료구조는 웬만하면 컬랙션을 사용한다.

<br>

- 주요 자료구조 : 우선순위 큐, 큐, 스택

    ```java
    PriorityQueue<Integer> pq = new PriorityQueue<>();

    값 삽입 : offer(value);
    값 조회만 : peek();
    값 반환 + 삭제 : poll();


    Queue<Integer> q = new ArrayDeque<>();

    값 삽입 : offer(value);
    값 조회만 : peek();
    값 반환 + 삭제 : poll();


    Deque<Integer> stk = new ArrayDeque<>();

    값 삽입 : push(value);
    값 조회만 : peek();
    값 반환 + 삭제 : poll();
    ```

<br>

### 정렬
- 일반 [] 배열 정렬: `Arrays.sort(arr);`
- 일반 [] 내림차순 정렬: `Arrays.sort(arr, Collections.reverseOrder());`
    
    (단, 기본형인 경우에는 적용 불가. int라면 래퍼형 `Integer[]`로 변경해야 함)
    
- 컬렉션(List 등) 정렬: `Collections.sort(list);`
- 내림차순 정렬: `Collections.sort(list, Collections.reverseOrder());`

<br>

- 일반 [] 배열 범위 정렬 : Arrays.sort(arr, 0, n); // 0번 인덱스부터 n - 1번 인덱스까지 정렬

- 컬랙션 배열 범위 정렬 : subList 메서드를 통해 범위 정렬 가능
    ```java
    List<Integer> list = new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1));
        
        // 인덱스 1부터 3까지(4는 제외)만 정렬하고 싶을 때
        // [4, 3, 2] 부분만 오름차순 정렬
        Collections.sort(list.subList(1, 4)); // st, ed - 1

        System.out.println(list); // 출력: [5, 2, 3, 4, 1]
    ```

<br>

- Comparable, Comparator

    내가 만든 클래스가 정렬 가능하려면, Comparable 인터페이스를 구현해야 하는데, compareTo 메서드를 재정의하면 된다.
    
    여기서의 정렬 기준이 클래스의 기본 정렬 방식이 된다.

    ```java
    // Comparable
    class Info implements Comparable<Info> {
        int start;
        int end;

        public Info(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Info other) {
            if (this.end == other.end) {
                return Integer.compare(this.start, other.start); // 시작 시각이 빠르게
            }

            return Integer.compare(this.end, other.end); // 오름차순 정렬
        }
    }

    Collections.sort(infos); // List<Info> infos = new ArrayList<>(); compareTo 기준으로 정렬
    ```

    <br>

    기본은 위처럼 compareTo를 따라가지만, 특정 상황에서 다른 정렬 기준이 필요할 수 있다.
    
    이럴 때에는 Comparator 인터페이스를 구현하는 클래스를 생성한 후 sort의 두 번째 인자로 클래스 인스턴스를 넣어주면 된다.

    Comparator 내 compare에서 정의된 정렬 방식이 Comparable의 compareTo 정렬 방식을 덮어쓴다.

    ```java
    // Comparator
    class StartComparator implements Comparator<Info> {
        @Override
        public int compare(Info i1, Info i2) {
            return Integer.compare(i2.start, i1.start); // 시작 시각이 느리게
        }
    }

    Collections.sort(infos, new StartComparator()); // List<Info> infos = new ArrayList<>(); 시작 시각이 느리게 정렬
    ```
    
    <br>
    
    일반 [] 정렬은 원시 타입의 경우 Comparator 사용 불가. 사용자 정의 클래스나 래퍼 타입만 사용 가능하다.
    
    원시 타입은 sort()에서 Comparator나 reverseOrder() 등의 정렬 조건을 줄 수 없다. 기본 오름차순 정렬만 가능하다.

<br>

- 람다 표현식으로 Comparator를 파라미터 위치에서 직접 구현하기. 특별한 경우가 아니라면 코테에서 기본으로 사용한다.

    ```java
    class User {
        Long id;
        String name;

        public User(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "User{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {
        List<User> users = new ArrayList<>();
        users.add(new User(3L, "b"));
        users.add(new User(1L, "c"));
        users.add(new User(2L, "a"));

        Collections.sort(users, (u1, u2) -> Long.compare(u1.id, u2.id)); // Integer.compare(a, b)도 마찬가지

        for(User u : users) {
            System.out.println(u.toString()); // 숫자 기준 정렬
        }

        Collections.sort(users, (u1, u2) -> u1.name.compareTo(u2.name)); // a.compareTo(b)

        for(User u : users) {
            System.out.println(u.toString()); // 문자열 기준 정렬
        }
    }

    User{id=1, name='c'}
    User{id=2, name='a'}
    User{id=3, name='b'}
    User{id=2, name='a'}
    User{id=3, name='b'}
    User{id=1, name='c'}
    ```