class Solution {
    public int[][] findFarmland(int[][] land) {
        return mySol(land);
    }

    public int[][] mySol(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        UnionFind uf = new UnionFind(m * n);
        Set<Integer> groups = new HashSet();

        topdown(land, 0, 0, uf, groups);

        if (groups.isEmpty()) return new int[0][0];

        int[][] ans = new int[groups.size()][4];

        int index = 0;

        // System.out.println(Arrays.toString(uf.parents) + "\n");

        for (int group : groups) {
            ans[index][0] = uf.min[group] / n;
            ans[index][1] = uf.min[group] % n;
            ans[index][2] = uf.max[group] / n;
            ans[index][3] = uf.max[group] % n;

            // System.out.println("group:%d, min:%d, max:%d".formatted(group, uf.min[group], uf.max[group]));

            index++;
        }

        return ans;
    }

    private void topdown(int[][] land, int i, int j, UnionFind uf, Set<Integer> groups) {
        int m = land.length;
        int n = land[0].length;

        if (!isValid(land, i, j) || (land[i][j] >> 1) > 0) return;

        land[i][j] |= (1 << 1);

        if ((land[i][j] & 1) == 1) {
            groups.add(uf.find(i * n + j));
        }

        int[][] dirs = { {0, 1}, {0, -1}, {1, 0}, {-1, 0} };

        for (int[] dir : dirs) {
            int ni = i + dir[0];
            int nj = j + dir[1];

            if (isValid(land, ni, nj)) {
                if ((land[i][j] & 1) == 1 && (land[ni][nj] & 1) == 1) {
                    int a = i * n + j;
                    int b = ni * n + nj;

                    uf.merge(a, b);

                    groups.remove(a);
                    groups.remove(b);

                    groups.add(uf.find(a));
                }

                if ((land[ni][nj] >> 1) == 0) {
                    topdown(land, ni, nj, uf, groups);
                }
            }
        }
    }

    private boolean isValid(int[][] land, int i, int j) {
        return i >= 0 && i < land.length && j >= 0 && j < land[0].length;
    }

    class UnionFind {
        int[] parents;
        int[] ranks;
        int[] min;
        int[] max;

        UnionFind(int n) {
            parents = new int[n];
            ranks = new int[n];
            min = new int[n];
            max = new int[n];

            for (int i = 0; i < n; i++) {
                parents[i] = i;
                min[i] = i;
                max[i] = i;
            }
        }

        int find(int a) {
            if (parents[a] != a) {
                parents[a] = find(parents[a]);
            }

            return parents[a];
        }

        void merge(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) return;

            if (ranks[a] >= ranks[b]) {
                parents[b] = a;

                min[a] = Math.min(min[a], min[b]);
                max[a] = Math.max(max[a], max[b]);

                if (ranks[a] == ranks[b]) {
                    ranks[a]++;
                }
            } else {
                parents[a] = b;

                min[b] = Math.min(min[a], min[b]);
                max[b] = Math.max(max[a], max[b]);
            }
        }
    }
}