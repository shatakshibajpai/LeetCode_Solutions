class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n) return false;
        int[] left = new int[m + 1];
        int[] right = new int[m + 1];
        int j = 0;
        left[0] = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }
            if (j == n) left[i + 1] = n + 1;
            else left[i + 1] = ++j;
        }
        j = n - 1;
        right[m] = n;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }
            if (j < 0) right[i] = -1;
            else right[i] = j--;
        }
        for (int i = 0; i < m; i++) {
            if (left[i] != n + 1 &&
                right[i + 1] != -1 &&
                left[i] < right[i + 1]) {
                return true;
            }
        }
        return false;
    }
}