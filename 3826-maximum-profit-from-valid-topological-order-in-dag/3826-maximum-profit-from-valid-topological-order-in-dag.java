class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        return editorial(n, edges, score);
    }

    public int editorial(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] f = new int[1 << n];
        java.util.Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < 1 << n; ++s) {
            if (f[s] == -1) {
                continue;
            }
            int pos = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; ++v) {
                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
                    continue;
                }
                int t = s | (1 << v);
                f[t] = Math.max(f[t], f[s] + pos * score[v]);
            }
        }
        return f[(1 << n) - 1];
    }

    public int mySol_fail(int n, int[][] edges, int[] score) {
        Map<Integer, List<Integer>> graph = new HashMap();
        int[] indegree = new int[n];

        for (int[] edge : edges) {
            graph.computeIfAbsent(edge[0], k -> new ArrayList()).add(edge[1]);
            indegree[edge[1]]++;
        }

        Queue<int[]> queue = new PriorityQueue<>((a, b) -> {
            // return a[0] != b[0] ? a[0] - b[0] : score[a[1]] - score[b[1]];
            return score[a[1]] - score[b[1]];
        });

        int round = 0;

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(new int[] {round, i});
            }
        }

        System.out.println(graph);

        int position = 0;
        int ans = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- > 0) {
                int r = queue.peek()[0];
                int node = queue.poll()[1];
                position++;

                ans += score[node] * position;

                System.out.println("round:%d, node:%d, score:%d, positin:%d".formatted(r, node, score[node], position));

                if (!graph.containsKey(node)) continue;

                for (int next : graph.get(node)) {
                    if (--indegree[next] == 0) {
                        queue.add(new int[] {round + 1, next});
                    }
                }
            }

            round++;
        }

        System.out.println("n:%d, position:%d".formatted(n, position));

        return ans;
    }
}