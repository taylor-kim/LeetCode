class Solution {
    public int findCenter(int[][] edges) {
        return mySol(edges);
    }

    public int mySol(int[][] edges) {
        int node = -1;
        int count = 1;

        for (int[] edge : edges) {
            if (node != edge[0]) {
                if (--count == 0) {
                    node = edge[0];
                    count = 1;
                }
            } else {
                count++;
            }

            // System.out.println("node:%d, count:%d".formatted(node, count));

            if (node != edge[1]) {
                if (--count == 0) {
                    node = edge[1];
                    count = 1;
                }
            } else {
                count++;
            }

            // System.out.println("node:%d, count:%d\n".formatted(node, count));
        }

        return node;
    }
}