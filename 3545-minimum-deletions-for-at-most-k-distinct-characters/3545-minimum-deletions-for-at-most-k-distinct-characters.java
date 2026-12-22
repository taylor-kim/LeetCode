class Solution {
    public int minDeletion(String s, int k) {
        return editorial(s, k);
    }

    public int editorial(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int ans = 0;

        for (int i = 0; i < freq.length - k; i++) {
            ans += freq[i];
        }

        return ans;
    }

    public int mySol(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int remains = 0;

        for (int count : freq) {
            if (count == 0) continue;

            remains++;
        }

        int ans = 0;
        int index = 0;

        while (remains > k) {
            while (index < freq.length && freq[index] == 0) {
                index++;
            }

            if (index < freq.length) {
                ans += freq[index++];
            } else {
                break;
            }

            remains--;
        }

        return ans;
    }
}