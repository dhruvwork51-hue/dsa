import java.util.*;

class Solution {
    private String s1;
    private String s2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        // The absolute difference cannot exceed the total length of
        // the numeric chunks in either string.
        int limit = 1000;
        memo = new Boolean[s1.length() + 1][s2.length() + 1][2 * limit + 1];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int offset = 1000;
        if (memo[i][j][diff + offset] != null) {
            return memo[i][j][diff + offset];
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        boolean answer = false;

        // Parse a number chunk from s1. A chunk has at most 3 digits.
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int value = 0;
            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                value = value * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + value)) {
                    answer = true;
                    break;
                }
            }
        }

        // Parse a number chunk from s2.
        if (!answer && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int value = 0;
            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                value = value * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - value)) {
                    answer = true;
                    break;
                }
            }
        }

        // Consume unmatched wildcard characters from s1.
        if (!answer && diff > 0 && j < s2.length()
                && !Character.isDigit(s2.charAt(j))) {
            answer = dfs(i, j + 1, diff - 1);
        }

        // Consume unmatched wildcard characters from s2.
        if (!answer && diff < 0 && i < s1.length()
                && !Character.isDigit(s1.charAt(i))) {
            answer = dfs(i + 1, j, diff + 1);
        }

        // If neither side has unmatched wildcard characters, literals must match.
        if (!answer && diff == 0 && i < s1.length() && j < s2.length()
                && !Character.isDigit(s1.charAt(i))
                && !Character.isDigit(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            answer = dfs(i + 1, j + 1, 0);
        }

        memo[i][j][diff + offset] = answer;
        return answer;
    }
}