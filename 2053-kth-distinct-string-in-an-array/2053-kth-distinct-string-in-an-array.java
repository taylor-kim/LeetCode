class Solution {
    public String kthDistinct(String[] arr, int k) {
        return mySol(arr, k);
    }

    public String mySol(String[] arr, int k) {
        Map<String, Integer> counter = new HashMap();

        for (String s : arr) {
            counter.put(s, counter.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (counter.get(s) == 1) {
                k--;

                if (k == 0) return s;
            }
        }

        return "";
    }
}