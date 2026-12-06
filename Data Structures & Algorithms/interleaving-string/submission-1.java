class Solution {
    boolean dfs(String s1, String s2, String s3, int p1, int p2, int[][] dp) {
        if(p1 == s1.length() && p2 == s2.length()) {
            return true;
        }
        if(dp[p1][p2] != -1) {
            return dp[p1][p2] == 0 ? false : true;
        }
        boolean result = false;
        if(p1 < s1.length() && s1.charAt(p1) == s3.charAt(p1+p2)) {
            result = result || dfs(s1, s2, s3, p1+1, p2, dp);
        }
        if(p2 < s2.length() && s2.charAt(p2) == s3.charAt(p1+p2)) {
            result = result | dfs(s1, s2, s3, p1, p2+1, dp);
        }
        dp[p1][p2] = result ? 1 : 0; 
        return result;
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        if(s1.length() + s2.length() != s3.length()) {
            return false;
        }
        int[][] dp = new int[s1.length()+1][s2.length()+1];

        for(int i = 0; i <= s1.length(); i++) {
            for(int j = 0; j <= s2.length(); j++) {
                dp[i][j] = -1;
            }
        }    

        return dfs(s1, s2, s3, 0, 0, dp);
    }
}
