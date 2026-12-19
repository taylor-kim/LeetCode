class Solution {
    public boolean isPrefixString(String s, String[] words) {
        return mySol(s, words);
    }

    public boolean mySol(String s, String[] words) {
        int n = s.length();
        int match = 0;

        for (int i = 0; i < words.length && match < n; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                if (match >= n) return false;

                if (s.charAt(match) == words[i].charAt(j)) {
                    match++;
                } else {
                    return false;
                }
            }
        }

        return match == n;
    }
}