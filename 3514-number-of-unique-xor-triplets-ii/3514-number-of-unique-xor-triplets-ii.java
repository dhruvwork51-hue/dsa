class Solution {
    public int uniqueXorTriplets(int[] nums) {
        boolean[] present = new boolean[2048];
        boolean[] pairs = new boolean[2048];
        boolean[] triplets = new boolean[2048];

        for (int num : nums) {
            present[num] = true;
        }

        for (int i = 0; i < 2048; i++) {
            if (present[i]) {
                for (int j = 0; j < 2048; j++) {
                    if (present[j]) {
                        pairs[i ^ j] = true;
                    }
                }
            }
        }

        for (int i = 0; i < 2048; i++) {
            if (pairs[i]) {
                for (int j = 0; j < 2048; j++) {
                    if (present[j]) {
                        triplets[i ^ j] = true;
                    }
                }
            }
        }

        int ans = 0;

        for (boolean b : triplets) {
            if (b) {
                ans++;
            }
        }

        return ans;
    }
}