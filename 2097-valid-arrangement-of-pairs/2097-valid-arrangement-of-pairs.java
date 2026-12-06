
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> map = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for(int[] p : pairs) {
            map.computeIfAbsent(p[1], k -> new ArrayDeque<>()).push(p[0]);
            out.merge(p[0], 1, Integer::sum);
        }

        int last = pairs[0][1];

        for(var e : map.entrySet()) {
            if(e.getValue().size() > out.getOrDefault(e.getKey(), 0)) {
                last = e.getKey();
                break;
            }
        }

        int[][] ans = new int[pairs.length][];
        int n = 0;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(last);

        while(!st.isEmpty()) {
            Deque<Integer> starts = map.get(st.peek());

            if(starts != null && !starts.isEmpty()) {
                st.push(starts.pop());
            } else {
                int a = st.pop();

                if(!st.isEmpty()) {
                    ans[n++] = new int[]{a, st.peek()};
                }
            }
        }

        return ans;
    }
}
