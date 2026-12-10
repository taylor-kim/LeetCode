class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        return editorial(nums, operations);
    }

    public int[] editorial(int[] nums, int[][] operations) {
        Map<Integer, Integer> indices = new HashMap();

        for (int i = 0; i < nums.length; i++) {
            indices.put(nums[i], i);
        }

        for (int[] op : operations) {

            int removed = indices.remove(op[0]);

            indices.put(op[1], removed);
        }

        for (int num : indices.keySet()) {
            nums[indices.get(num)] = num;
        }

        return nums;
    }

    public int[] mySol_improved(int[] nums, int[][] operations) {
        Map<Integer, List<Integer>> indices = new HashMap();

        for (int i = 0; i < nums.length; i++) {
            indices.computeIfAbsent(nums[i], k -> new LinkedList()).add(i);
        }

        for (int[] op : operations) {
            if (!indices.containsKey(op[0])) continue;

            List<Integer> removed = indices.remove(op[0]);

            indices.computeIfAbsent(op[1], k -> new LinkedList()).addAll(removed);
        }

        for (int num : indices.keySet()) {
            for (int i : indices.get(num)) {
                nums[i] = num;
            }
        }

        return nums;
    }

    public int[] mySol(int[] nums, int[][] operations) {
        Map<Integer, Set<Integer>> indices = new HashMap();

        for (int i = 0; i < nums.length; i++) {
            indices.computeIfAbsent(nums[i], k -> new HashSet()).add(i);
        }

        for (int[] op : operations) {
            if (!indices.containsKey(op[0])) continue;

            Set<Integer> removed = indices.remove(op[0]);

            indices.computeIfAbsent(op[1], k -> new HashSet()).addAll(removed);
        }

        for (int num : indices.keySet()) {
            for (int i : indices.get(num)) {
                nums[i] = num;
            }
        }

        return nums;
    }
}