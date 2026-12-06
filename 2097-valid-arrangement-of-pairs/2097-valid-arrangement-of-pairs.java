class Solution {
    List<int[]> ans = new ArrayList<>();
    Map<Integer, List<Integer>> graph = new HashMap<>();

    public int[][] validArrangement(int[][] pairs) {
        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
        }

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        int n = ans.size();
        int[][] res = new int[n][2];

        for (int i = 0; i < n; i++) {
            res[i] = ans.get(n - 1 - i);
        }

        return res;
    }

    void dfs(int node) {
        List<Integer> list = graph.get(node);

        while (list != null && !list.isEmpty()) {
            int next = list.remove(list.size() - 1);
            dfs(next);
            ans.add(new int[]{node, next});
        }
    }
}