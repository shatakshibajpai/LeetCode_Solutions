import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] items = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
            items[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
            items[group[i]].add(i);
        }

        int[] groupIn = new int[m];
        int[] itemIn = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemIn[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIn[group[i]]++;
                }
            }
        }

        List<Integer> sortedGroups = topo(groupGraph, groupIn, m);

        if (sortedGroups.size() != m) return new int[0];

        int[] ans = new int[n];
        int idx = 0;

        for (int g : sortedGroups) {
            List<Integer> sorted = topoItems(items[g], itemGraph, itemIn);

            if (sorted.size() != items[g].size())
                return new int[0];

            for (int x : sorted) {
                ans[idx++] = x;
            }
        }

        return ans;
    }

    List<Integer> topo(List<Integer>[] graph, int[] indegree, int n) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0)
                    q.offer(v);
            }
        }

        return res;
    }

    List<Integer> topoItems(List<Integer> items, List<Integer>[] graph, int[] indegree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        for (int x : items) {
            if (indegree[x] == 0) q.offer(x);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);

            for (int v : graph[u]) {
                if (--indegree[v] == 0)
                    q.offer(v);
            }
        }

        return res;
    }
}