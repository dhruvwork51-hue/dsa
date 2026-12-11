class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                prefix[i] = m;
            } else {
                prefix[i] = j++;
            }
        }

        if (prefix[n - 1] < m) {
            return true;
        }

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                suffix[i] = -1;
            } else {
                suffix[i] = j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}