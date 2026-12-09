class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        return mySol_after_sol2(s, sub, mappings);
    }

    public boolean mySol_after_sol2(String s, String sub, char[][] mappings) {
        long[] map = new long[62];

        for (char[] each : mappings) {
            map[id(each[0])] |= (1l << id(each[1]));
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m - 1 < n; i++) {
            int match = 0;
            for (int j = 0; j < m; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (c1 == c2 || (map[id(c2)] & (1l << id(c1))) > 0) {
                    if (j == m - 1) return true;
                } else {
                    break;
                }
            }
        }

        return false;
    }

    private int id(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }

        if ('A' <= c && c <= 'Z') {
            return c - 'A' + 10;
        }

        return c - 'a' + 36;
    }

    public boolean mySol_after_sol(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap();

        for (char[] each : mappings) {
            map.computeIfAbsent(each[0], k -> new HashSet()).add(each[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m - 1 < n; i++) {
            int match = 0;
            for (int j = 0; j < m; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (c1 == c2 || (map.containsKey(c2) && map.get(c2).contains(c1))) {
                    if (j == m - 1) return true;
                } else {
                    break;
                }
            }
        }

        return false;
    }
}