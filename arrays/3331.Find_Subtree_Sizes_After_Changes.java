
import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }

        int[] ans = new int[n];
        int[] newParent = new int[n];
        int[] last = new int[26];
        int[] previous = new int[n];

        Arrays.fill(last, -1);
        Arrays.fill(ans, 1);

        Stack<Integer> st = new Stack<>();
        st.push(1);

        while (!st.isEmpty()) {
            int val = st.pop();

            if (val > 0) {
                int node = val - 1;
                int ch = s.charAt(node) - 'a';

                previous[node] = last[ch];

                if (last[ch] != -1) {
                    newParent[node] = last[ch];
                } else {
                    newParent[node] = parent[node];
                }

                last[ch] = node;

                st.push(-(node + 1));

                for (int child : tree[node]) {
                    st.push(child + 1);
                }

            } else {
                int node = -val - 1;
                int ch = s.charAt(node) - 'a';

                last[ch] = previous[node];

                int p = newParent[node];

                if (p != -1) {
                    ans[p] += ans[node];
                }
            }
        }

        return ans;
    }
}
