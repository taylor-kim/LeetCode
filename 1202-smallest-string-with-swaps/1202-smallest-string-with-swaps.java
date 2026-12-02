class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        return mySol(s, pairs);
    }

    public String mySol(String s, List<List<Integer>> pairs) {
        UnionFind uf = new UnionFind(s);

        for (List<Integer> pair : pairs) {
            uf.merge(pair.get(0), pair.get(1));
        }

        StringBuilder sb = new StringBuilder();
        sb.append(s);

        // uf.printWords();

        for (int i = 0; i < s.length(); i++) {
            int[] words = uf.words[uf.find(i)];

            for (int j = 0; j < words.length; j++) {
                if (words[j] > 0) {
                    sb.setCharAt(i, (char)(j + 'a'));
                    words[j]--;
                    break;
                }
            }
        }

        return sb.toString();
    }

    public class UnionFind {
        int[] parents;
        int[][] words;
        int[] ranks;

        public UnionFind(String s) {
            int n = s.length();

            parents = new int[n];
            words = new int[n][26];
            ranks = new int[n];

            for (int i = 0; i < n; i++) {
                parents[i] = i;
                words[i][s.charAt(i) - 'a']++;
            }
        }

        public int find(int a) {
            if (parents[a] != a) {
                parents[a] = find(parents[a]);
            }

            return parents[a];
        }

        public void merge(int a, int b) {
            a = find(a);
            b = find(b);

            if (a == b) return;

            if (ranks[a] >= ranks[b]) {
                parents[b] = a;

                if (ranks[a] == ranks[b]) {
                    ranks[a]++;
                }

                for (int i = 0; i < 26; i++) {
                    words[a][i] += words[b][i];
                    words[b][i] = 0;
                }
            } else {
                parents[a] = b;

                for (int i = 0; i < 26; i++) {
                    words[b][i] += words[a][i];
                    words[a][i] = 0;
                }
            }
        }

        public void printWords() {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < parents.length; i++) {
                sb.append("[i:%d, p:%d], ".formatted(i, find(i)));
            }

            System.out.println(sb.toString());

            for (int[] each : words) {
                System.out.println(Arrays.toString(each));
            }
        }
    }
}