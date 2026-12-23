class Solution {

    public long appealSum(String s) {
        long ans = 0;
        long dp = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            dp += i - lastSeen[c];
            ans += dp;
            lastSeen[c] = i;
        }

        return ans;
    }
}
