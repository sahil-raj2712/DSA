
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        List<Integer>[] items = new ArrayList[n];
        List<Integer>[] groups = new ArrayList[m];
        int[] in1 = new int[n], in2 = new int[m];

        for (int i = 0; i < n; i++) items[i] = new ArrayList<>();
        for (int i = 0; i < m; i++) groups[i] = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                items[prev].add(i);
                in1[i]++;

                if (group[prev] != group[i]) {
                    groups[group[prev]].add(group[i]);
                    in2[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topo(items, in1);
        List<Integer> groupOrder = topo(groups, in2);

        if (itemOrder.size() != n || groupOrder.size() != m)
            return new int[0];

        List<Integer>[] list = new ArrayList[m];
        for (int i = 0; i < m; i++) list[i] = new ArrayList<>();

        for (int i : itemOrder) list[group[i]].add(i);

        List<Integer> ans = new ArrayList<>();
        for (int g : groupOrder) ans.addAll(list[g]);

        return ans.stream().mapToInt(i -> i).toArray();
    }

    List<Integer> topo(List<Integer>[] graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++)
            if (indegree[i] == 0) q.offer(i);

        while (!q.isEmpty()) {
            int u = q.poll();
            ans.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0) q.offer(v);
            }
        }

        return ans;
    }
}
