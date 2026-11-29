class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        return gpt(n, restrictions, requests);
    }

    public boolean[] gpt(int n, int[][] rest, int[][] req) {
        UnionFind friends = new UnionFind(n);

        boolean[] ans = new boolean[req.length];

        for (int i = 0; i < req.length; i++) {
            int a = friends.find(req[i][0]);
            int b = friends.find(req[i][1]);

            if (a == b) {
                ans[i] = true;
                continue;
            }

            ans[i] = true;

            for (int[] r : rest) {
                int x = friends.find(r[0]);
                int y = friends.find(r[1]);

                if ((x == a && y == b) || (x == b && y == a)) {
                    ans[i] = false;
                    break;
                }
            }

            if (ans[i]) {
                friends.merge(a, b);
            }
        }

        return ans;
    }

    public boolean[] mySol2_ai_assisted(int n, int[][] rest, int[][] req) {
        Map<Integer, Set<Integer>> cant = new HashMap();
        Map<Integer, Set<Integer>> friends = new HashMap();

        for (int[] r : rest) {
            cant.computeIfAbsent(r[0], k -> new HashSet()).add(r[1]);
            cant.computeIfAbsent(r[1], k -> new HashSet()).add(r[0]);
        }

        boolean[] ans = new boolean[req.length];

        System.out.println(cant);

        for (int i = 0; i < req.length; i++) {
            int a = req[i][0];
            int b = req[i][1];

            Set<Integer> visit = new HashSet();

            friends.computeIfAbsent(a, k -> new HashSet()).add(b);
            friends.computeIfAbsent(b, k -> new HashSet()).add(a);

            if (canFriends(friends, cant, a, b, visit)) {
                ans[i] = true;
            } else {
                friends.get(a).remove(b);
                friends.get(b).remove(a);
            }
        }

        return ans;
    }

    private boolean canFriends(Map<Integer, Set<Integer>> friends, Map<Integer, Set<Integer>> cant, int a, int b, Set<Integer> visit) {
        System.out.println("a:%d, b:%d".formatted(a, b));
        if (cant.containsKey(a) && cant.get(a).contains(b)) return false;

        visit.add(a);

        if (!friends.containsKey(a)) return true;

        for (int c : friends.get(a)) {
            if (cant.containsKey(a) && cant.get(a).contains(c)) return false;

            if (visit.add(c) && !canFriends(friends, cant, c, b, visit)) return false;
        }

        return true;
    }

    public boolean[] mySol_fail(int n, int[][] rest, int[][] req) {
        UnionFind cant = new UnionFind(n);
        UnionFind friends = new UnionFind(n);

        for (int[] r : rest) {
            cant.merge(r[0], r[1]);
        }

        boolean[] ans = new boolean[req.length];

        for (int i = 0; i < req.length; i++) {
            int a = req[i][0];
            int b = req[i][1];

            if (cant.find(a) == cant.find(b)) continue;

            int fa = friends.find(a);
            int fb = friends.find(b);

            if (cant.find(fa) == cant.find(fb)) continue;

            friends.merge(a, b);

            ans[i] = true;
        }

        return ans;
    }

    class UnionFind {
        int[] parents;
        int[] ranks;

        UnionFind(int n) {
            parents = new int[n];
            ranks = new int[n];

            for (int i = 0; i < n; i++) {
                parents[i] = i;
                ranks[i] = 0;
            }
        }

        void merge(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) return;

            if (ranks[a] >= ranks[b]) {
                parents[b] = a;

                if (ranks[a] == ranks[b]) {
                    ranks[a]++;
                }
            } else {
                parents[a] = b;
            }
        }

        int find(int a) {
            if (parents[a] != a) {
                parents[a] = find(parents[a]);
            }

            return parents[a];
        }
    }
}