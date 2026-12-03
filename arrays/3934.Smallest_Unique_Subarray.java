import java.util.*;
class Solution {
    static final long MOD1 = 1_000_000_007L;
    static final long MOD2 = 1_000_000_009L;
    static final long BASE = 233;
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        long[] h1 = new long[n + 1];
        long[] h2 = new long[n + 1];
        long[] p1 = new long[n + 1];
        long[] p2 = new long[n + 1];
        p1[0] = 1;
        p2[0] = 1;
        for (int i = 1; i <= n; i++) {
            p1[i] = p1[i - 1] * BASE % MOD1;
            p2[i] = p2[i - 1] * BASE % MOD2;

            h1[i] = (h1[i - 1] * BASE + nums[i - 1]) % MOD1;
            h2[i] = (h2[i - 1] * BASE + nums[i - 1]) % MOD2;
        }
        int left = 1, right = n;
        int ans = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(n, mid, h1, h2, p1, p2)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
    private boolean check(int n, int len,
                          long[] h1, long[] h2,
                          long[] p1, long[] p2) {
        Map<String, Integer> map = new HashMap<>();
        for (int i = len; i <= n; i++) {
            long hash1 = (h1[i] - h1[i - len] * p1[len] % MOD1 + MOD1) % MOD1;
            long hash2 = (h2[i] - h2[i - len] * p2[len] % MOD2 + MOD2) % MOD2;

            String key = hash1 + "," + hash2;

            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        for (int count : map.values()) {
            if (count == 1) {
                return true;
            }
        }
        return false;
    }
}
