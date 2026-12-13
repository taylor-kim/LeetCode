class Solution {
    public String replaceDigits(String s) {
        return mySol(s);
    }

    public String mySol(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (i % 2 == 1) {
                char c1 = s.charAt(i - 1);
                int c2 = (s.charAt(i) - '0');

                char c = (char)(c1 + c2);
                sb.append(c);
            } else {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}