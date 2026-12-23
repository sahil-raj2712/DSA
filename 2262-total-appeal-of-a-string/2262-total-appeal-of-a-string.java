class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long appeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            appeal += i - last[c];
            ans += appeal;
            last[c] = i;
        }

        return ans;
    }
}