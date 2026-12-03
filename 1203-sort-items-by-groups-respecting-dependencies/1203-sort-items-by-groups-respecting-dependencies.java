import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {
        int[] groupOf = group.clone();
        int groupCount = m;

        // Give each ungrouped item its own group.
        for (int item = 0; item < n; item++) {
            if (groupOf[item] == -1) {
                groupOf[item] = groupCount++;
            }
        }

        List<List<Integer>> itemGraph = emptyLists(n);
        List<List<Integer>> groupGraph = emptyLists(groupCount);
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int item = 0; item < n; item++) {
            int targetGroup = groupOf[item];

            for (int prerequisite : beforeItems.get(item)) {
                itemGraph.get(prerequisite).add(item);
                itemIndegree[item]++;

                int sourceGroup = groupOf[prerequisite];
                if (sourceGroup != targetGroup) {
                    groupGraph.get(sourceGroup).add(targetGroup);
                    groupIndegree[targetGroup]++;
                }
            }
        }

        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);

        if (itemOrder.size() != n || groupOrder.size() != groupCount) {
            return new int[0];
        }

        // Preserve the topological order within each group.
        List<List<Integer>> itemsByGroup = emptyLists(groupCount);
        for (int item : itemOrder) {
            itemsByGroup.get(groupOf[item]).add(item);
        }

        int[] answer = new int[n];
        int index = 0;
        for (int groupId : groupOrder) {
            for (int item : itemsByGroup.get(groupId)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    private List<List<Integer>> emptyLists(int size) {
        List<List<Integer>> lists = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            lists.add(new ArrayList<>());
        }
        return lists;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph,
                                          int[] indegree) {
        Queue<Integer> ready = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(graph.size());

        for (int node = 0; node < graph.size(); node++) {
            if (indegree[node] == 0) {
                ready.offer(node);
            }
        }

        while (!ready.isEmpty()) {
            int node = ready.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }

        return order;
    }
}