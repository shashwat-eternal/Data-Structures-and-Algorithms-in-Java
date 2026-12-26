class Solution {
    public long appealSum(String s) {
        long ans = 0;
        long current = 0;
        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            current += i + 1 - last[c];
            ans += current;
            last[c] = i + 1;
        }

        return ans;
    }
}
