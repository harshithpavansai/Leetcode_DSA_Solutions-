class Solution {
    public int maximumRemovals(String s, String p, int[] removable) {
        int low = 0;
        int high = removable.length;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            boolean[] removed = new boolean[s.length()];

            for (int i = 0; i < mid; i++) {
                removed[removable[i]] = true;
            }

            int j = 0;

            for (int i = 0; i < s.length(); i++) {
                if (!removed[i] && j < p.length() && s.charAt(i) == p.charAt(j)) {
                    j++;
                }
            }

            if (j == p.length()) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}