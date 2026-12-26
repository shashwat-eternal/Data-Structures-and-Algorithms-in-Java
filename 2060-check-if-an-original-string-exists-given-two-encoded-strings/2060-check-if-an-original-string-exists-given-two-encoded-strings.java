class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (diff < -1000 || diff > 1000) return false;

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean ans = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int p = i; p < s1.length() && p < i + 3 && Character.isDigit(s1.charAt(p)); p++) {
                num = num * 10 + s1.charAt(p) - '0';

                if (dfs(s1, s2, p + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int p = j; p < s2.length() && p < j + 3 && Character.isDigit(s2.charAt(p)); p++) {
                num = num * 10 + s2.charAt(p) - '0';

                if (dfs(s1, s2, i, p + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
        }

        if (!ans && diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
        }

        if (!ans && diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
        }

        return memo[i][j][diff + 1000] = ans;
    }
}