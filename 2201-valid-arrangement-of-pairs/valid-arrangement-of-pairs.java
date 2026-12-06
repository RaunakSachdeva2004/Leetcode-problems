
class Solution {
    Map<Integer, Stack<Integer>> adj = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);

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

        int[][] result = new int[ans.size()][2];

        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(ans.size() - 1 - i);
        }

        return result;
    }

    void dfs(int node) {
        Stack<Integer> stack = adj.get(node);

        while (stack != null && !stack.isEmpty()) {
            int next = stack.pop();
            dfs(next);
            ans.add(new int[]{node, next});
        }
    }
}
