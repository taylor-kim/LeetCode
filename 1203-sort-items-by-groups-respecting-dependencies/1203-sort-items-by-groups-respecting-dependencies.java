class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        return official(n, m, group, beforeItems);
    }

    public int[] official(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int vGroup = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = vGroup++;
            }
        }

        Map<Integer, List<Integer>> itemsGraph = new HashMap();
        int[] itemsIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            itemsGraph.put(i, new ArrayList());
        }

        Map<Integer, List<Integer>> groupsGraph = new HashMap();
        int[] groupsIndegree = new int[vGroup];

        for (int i = 0; i < vGroup; i++) {
            groupsGraph.put(i, new ArrayList());
        }

        for (int item = 0; item < n; item++) {
            for (int before : beforeItems.get(item)) {
                itemsGraph.get(before).add(item);
                itemsIndegree[item]++;

                if (group[before] != group[item]) {
                    groupsGraph.get(group[before]).add(group[item]);
                    groupsIndegree[group[item]]++;
                }
            }
        }

        List<Integer> itemsOrder = topologySort(itemsGraph, itemsIndegree);
        List<Integer> groupsOrder = topologySort(groupsGraph, groupsIndegree);

        if (itemsOrder == null || groupsOrder == null) {
            return new int[0];
        }

        Map<Integer, List<Integer>> orderedItemsPerGroup = new HashMap();

        for (int item : itemsOrder) {
            if (!orderedItemsPerGroup.containsKey(group[item])) {
                orderedItemsPerGroup.put(group[item], new ArrayList());
            }

            orderedItemsPerGroup.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int i = 0;

        for (int g : groupsOrder) {
            if (orderedItemsPerGroup.get(g) == null) continue;

            for (int item : orderedItemsPerGroup.get(g)) {
                result[i++] = item;
            }
        }

        return result;
    }

    public List<Integer> topologySort(Map<Integer, List<Integer>> graph, int[] indgree) {
        List<Integer> result = new ArrayList();
        Queue<Integer> queue = new LinkedList();

        for (int i : graph.keySet()) {
            if (indgree[i] == 0) {
                queue.add(i);
            }
        }

        while (queue.size() > 0) {
            int item = queue.poll();
            result.add(item);

            for (int next : graph.get(item)) {
                if (--indgree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        return result.size() == graph.size() ? result : null;
    }

    public int[] tryAgain(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        Map<Integer, List<Integer>> itemsByGroup = new HashMap();
        Map<Integer, List<Integer>> topListByGroup = new HashMap();

        int vGroup = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = vGroup++;
            }

            if (!itemsByGroup.containsKey(group[i])) {
                itemsByGroup.put(group[i], new ArrayList());
            }

            itemsByGroup.get(group[i]).add(i);
        }

        for (int i = 0; i < vGroup; i++) {
            List<Integer> top = topologicalSort(itemsByGroup.get(i), group, beforeItems);

            if (top == null) return new int[0];

            topListByGroup.put(i, top);
        }

        List<List<Integer>> beforeGroups = getGroupDep(n, vGroup, beforeItems, group);

        List<Integer> groups = new ArrayList();

        for (int i = 0; i < vGroup; i++) groups.add(i);

        List<Integer> topGroup = topologicalSort(groups, null, beforeGroups);

        if (topGroup == null) return new int[0];

        List<Integer> result = new ArrayList();

        for (int g : topGroup) {
            result.addAll(topListByGroup.get(g));
        }

        int[] ans = new int[result.size()];

        for (int i = 0; i < ans.length; i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private List<Integer> topologicalSort(List<Integer> items, int[] group, List<List<Integer>> beforeItems) {
        List<Integer> result = new ArrayList();

        if (items == null || items.size() == 0) return result;

        Map<Integer, List<Integer>> nexts = new HashMap();
        Map<Integer, Integer> depMap = new HashMap();

        Queue<Integer> queue = new LinkedList();

        for (int item : items) {
            List<Integer> befores = beforeItems.get(item);
            List<Integer> remains = new ArrayList();
            int depCount = 0;

            for (int before : befores) {
                if (group != null && (group[before] != group[item])) {
                    remains.add(before);
                    continue;
                }

                if (!nexts.containsKey(before)) {
                    nexts.put(before, new ArrayList());
                }
                nexts.get(before).add(item);
                depCount++;
            }

            beforeItems.set(item, remains);

            depMap.put(item, depCount);

            if (depCount == 0) {
                queue.add(item);
            }
        }

        while (queue.size() > 0) {
            int item = queue.poll();

            result.add(item);

            if (nexts.get(item) == null) continue;

            for (int nextItem : nexts.get(item)) {
                depMap.put(nextItem, depMap.get(nextItem) - 1);

                if (depMap.get(nextItem) == 0) {
                    queue.add(nextItem);
                }
            }
        }

        if (result.size() != items.size()) {
            return null;
        }
        
        return result;
    }

    private List<List<Integer>> getGroupDep(int n, int m, List<List<Integer>> beforeItems, int[] group) {
        List<List<Integer>> beforeGroups = new ArrayList();

        for (int i = 0; i < m; i++) {
            beforeGroups.add(new ArrayList());
        }

        for (int i = 0; i < n; i++) {
            List<Integer> beforesForItem = beforeItems.get(i);
            List<Integer> beforesForGroup = beforeGroups.get(group[i]);

            for (int before : beforeItems.get(i)) {
                if (group[i] == group[before]) continue;

                if (!beforesForGroup.contains(group[before])) {
                    beforesForGroup.add(group[before]);
                }
            }
        }

        return beforeGroups;
    }
}