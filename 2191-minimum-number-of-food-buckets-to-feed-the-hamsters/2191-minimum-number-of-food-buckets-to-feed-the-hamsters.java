class Solution {
    public int minimumBuckets(String hamsters) {
        return editorial(hamsters);
    }

    public int editorial(String h) {
        int n = h.length();
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (h.charAt(i) == 'H') {
                if (i + 1 < n && h.charAt(i + 1) == '.') {
                    ans++;
                    i += 2;
                } else if (i - 1 >= 0 && h.charAt(i - 1) == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
        }

        return ans;
    }

    public int mySol3(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();

        int ans = 0;

        int index = 0;
        while (index + 2 < n) {
            if (arr[index] == 'H' && arr[index + 1] == '.' && arr[index + 2] == 'H') {
                ans++;
                arr[index] = 'X';
                arr[index + 1] = 'X';
                arr[index + 2] = 'X';

                index += 3;
            } else {
                index++;
            }
        }

        index = 0;

        while (index + 1 < n) {
            if ((arr[index] == 'H' && arr[index + 1] == '.') || (arr[index] == '.' && arr[index + 1] == 'H')) {
                arr[index] = 'X';
                arr[index + 1] = 'X';
                ans++;
                index += 2;
            } else {
                index++;
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') return -1;
        }

        return ans;
    }

    public int mySol2_fail(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();

        int[] lToR = new int[n];
        int[] rToL = new int[n];

        for (int i = 0; i < n; i++) {

            if (i + 1 < n && arr[i] == 'H' && arr[i + 1] == '.') {
                lToR[i + 1] = 1;
            }

            int j = n - i - 1;

            if (j > 0 && arr[j - 1] == '.' && arr[j] == 'H') {
                rToL[j - 1] = 1;
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (lToR[i] == 1 && rToL[i] == 1) {
                ans++;
                arr[i - 1] = 'X';
                arr[i + 1] = 'X';
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') ans++;
        }

        return ans;
    }

    public int mySol_fail(String hamsters) {
        int n = hamsters.length();
        int ans = 0;

        if (hamsters.indexOf("HH") >= 0) return -1;

        hamsters = hamsters.replaceAll(".H", "FH").replaceAll("H.", "HF");

        int index = 0;

        char[] arr = hamsters.toCharArray();

        while (index + 2 < n) {
            if (arr[index] == 'H' && arr[index + 1] == 'F' && arr[index + 2] == 'H') {
                ans++;
                arr[index] = '.';
                arr[index + 1] = '.';
                arr[index + 2] = '.';

                index += 3;
            } else {
                index++;
            }
        }

        index = 0;
        int hCount = 0;
        int fCount = 0;

        while (index < n) {
            if (arr[index] == 'H') {
                hCount++;
            } else if (arr[index] == 'F') {
                fCount++;
            }
            index++;
        }

        if (hCount > fCount) return -1;

        return ans + hCount;
    }
}