class Solution {
    int[] dp;
    public int numTrees(int n) {
        dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        if(n >= 2) dp[2] = 2;
        if(n >= 3) dp[3] = 5;
        return helper(n);
    }
    private int helper(int n) {
        if(dp[n] != 0) return dp[n];
        int total = 0;
        for(int i = 0; i < n; i++) {
            int l = i;
            int r = n-l-1;
            dp[l] = helper(l);
            dp[r] = helper(r);
            total += dp[l] * dp[r];
        }
        dp[n] = total;
        return dp[n];
    }
}