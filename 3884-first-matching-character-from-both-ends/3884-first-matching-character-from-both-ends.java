class Solution {
    public int firstMatchingIndex(String s) {
        return mySol(s);
    }

    public int mySol(String s) {
        int n = s.length();

        for (int i = 0; i < n / 2 + (n % 2); i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) return i;
        }

        return -1;
    }
}