class Solution {
    public int secondHighest(String s) {
        return mySol(s);
    }

    public int mySol(String s) {
        int[] d = new int[10];

        for (char c : s.toCharArray()) {
            if ('0' <= c && c <= '9') {
                d[c - '0']++;
            }
        }

        int count = 2;

        for (int i = 9; i >= 0; i--) {
            if (d[i] > 0) {
                if (--count == 0) {
                    return i;
                }
            }
        }

        return -1;
    }
}