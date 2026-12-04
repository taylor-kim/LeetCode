class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        return mySol_with_gpt(n, m, group, beforeItems);
    }

    public int[] mySol_with_gpt(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        Map<Integer, List<Integer>> graph = new HashMap();
        int[] indegree = new int[n];
        Map<Integer, Set<Integer>> indGroups = new HashMap();

        Map<Integer, Set<Integer>> graphG = new HashMap();

        int vg = m;

        for (int i = 0; i < n; i++) {
            if (group[i] < 0) {
                group[i] = vg++;
            }

            graph.put(i, new ArrayList());
        }

        for (int i = 0; i < vg; i++) {
            indGroups.computeIfAbsent(i, k -> new HashSet());
            graphG.put(i, new HashSet());
        }

        // System.out.println("group:%s".formatted(Arrays.toString(group)));

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                indegree[i]++;
                graph.get(prev).add(i);

                int prevG = group[prev];
                int nextG = group[i];

                // System.out.println("prevG:%d,%d, nextG:%d,%d".formatted(prevG, prev, nextG, i));

                if (prevG != nextG) {
                    indGroups.get(nextG).add(prevG);
                    graphG.get(prevG).add(nextG);
                }
            }
        }

        // if (hasCycle(graph, n)) {
        //     // System.out.println("hasCycle");
        //     return new int[0];
        // }

        // System.out.println(indGroups);
        // System.out.println(graph);

        Queue<Integer> queue = new LinkedList();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
                indegree[i]--;
            }
        }

        Map<Integer, List<Integer>> map = new HashMap();

        for (int i = 0; i < vg; i++) {
            map.put(i, new ArrayList());
        }

        int processed = 0;

        while (!queue.isEmpty()) {
            int item = queue.poll();
            processed++;

            map.get(group[item]).add(item);

            for (int next : graph.get(item)) {
                if (--indegree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        // if (processed != n) {
        //     return new int[0];
        // }

        for (int i = 0; i < vg; i++) {
            if (indGroups.get(i).size() == 0) {
                queue.add(i);
            }
        }

        List<Integer> list = new ArrayList();

        while (!queue.isEmpty()) {
            int g = queue.poll();
            list.addAll(map.get(g));

            for (int nextG : graphG.get(g)) {
                indGroups.get(nextG).remove(g);

                if (indGroups.get(nextG).size() == 0) {
                    queue.add(nextG);
                }
            }
        }

        if (list.size() < n) return new int[0];

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }

    private boolean hasCycle(Map<Integer, List<Integer>> graph, int n) {
        boolean[] visit = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visit[i]) {
                boolean[] stack = new boolean[n];
                if (hasCycle(graph, i, visit, stack)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean hasCycle(Map<Integer, List<Integer>> graph, int node, boolean[] visit, boolean[] stack) {
        if (visit[node]) return false;
        if (stack[node]) return true;

        stack[node] = true;
        visit[node] = true;

        for (int next : graph.getOrDefault(node, new ArrayList<>())) {
            if (hasCycle(graph, next, visit, stack)) return true;
        }
        
        stack[node] = false;

        return false;
    }

    // 6 -> 1
    // 5 -> 2
    // 6 -> 3
    // 3 -> 4
    // 4 -> 6
}