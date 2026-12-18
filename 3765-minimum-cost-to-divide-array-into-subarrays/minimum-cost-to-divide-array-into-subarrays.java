class Solution {
    private long f(long[] line, long x) {
        return line[0] * x + line[1];
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long total = 0;
        for (int x : cost)
            total += x;
        long a = 0, b = 0, dp = 0;
        long[][] q = new long[n + 1][2];
        int left = 0, right = 1;
        for (int i = 0; i < n; i++) {
            a += nums[i];
            b += cost[i];
            while (right - left > 1 &&
                   f(q[left], a) >= f(q[left + 1], a))
                left++;
            dp = a * b + f(q[left], a);
            long m = -b;
            long c = dp + k * (total - b);
            while (right - left > 1) {
                long m1 = q[right - 2][0];
                long c1 = q[right - 2][1];
                long m2 = q[right - 1][0];
                long c2 = q[right - 1][1];
                java.math.BigInteger p = java.math.BigInteger
                    .valueOf(c2 - c1)
                    .multiply(java.math.BigInteger.valueOf(m2 - m));
                java.math.BigInteger r = java.math.BigInteger
                    .valueOf(c - c2)
                    .multiply(java.math.BigInteger.valueOf(m1 - m2));
                if (p.compareTo(r) < 0)
                    break;
                right--;
            }
            q[right][0] = m;
            q[right][1] = c;
            right++;
        }
        return dp + k * total;
    }
}