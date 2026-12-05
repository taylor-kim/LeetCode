class Solution {
    public String resultingString(String s) {
        return editorial(s);
    }

    public String editorial(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty()) {
                int diff = Math.abs(stack.charAt(stack.length() - 1) - c);

                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }

    public String mySol(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s);

        int left = 0;
        int right = 1;

        while (right < sb.length()) {
            char l = sb.charAt(left);
            char r = sb.charAt(right);

            int diff = Math.abs(l - r);

            if (diff == 1 || diff == 25) {
                sb.deleteCharAt(right);
                sb.deleteCharAt(left);
                
                if (left > 0) {
                    left--;
                    right = left + 1;
                }
            } else {
                left++;
                right++;
            }
        }

        return sb.toString();
    }
}