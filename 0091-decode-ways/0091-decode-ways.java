class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') {
            return 0;
        }

        int twoBack = 1; // Ways to decode the prefix before the previous digit
        int oneBack = 1; // Ways to decode the prefix ending at the previous digit

        for (int i = 1; i < s.length(); i++) {
            int current = 0;

            if (s.charAt(i) != '0') {
                current += oneBack;
            }

            int pair = (s.charAt(i - 1) - '0') * 10
                     + (s.charAt(i) - '0');

            if (pair >= 10 && pair <= 26) {
                current += twoBack;
            }

            if (current == 0) {
                return 0;
            }

            twoBack = oneBack;
            oneBack = current;
        }

        return oneBack;
    }
}