import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];

        for (char c : s.toCharArray()) {
            frequency[c - 'a']++;
        }

        Arrays.sort(frequency);

        int distinct = 0;
        for (int count : frequency) {
            if (count > 0) {
                distinct++;
            }
        }

        int deletions = 0;
        for (int i = 0; i < 26 && distinct > k; i++) {
            if (frequency[i] > 0) {
                deletions += frequency[i];
                distinct--;
            }
        }

        return deletions;
    }
}