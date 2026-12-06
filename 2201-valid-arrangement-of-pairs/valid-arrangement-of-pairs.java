class Solution {

    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        int[][] ans = new int[pairs.length][2];

        int n = path.size();

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(n - 1 - i);
            ans[i][1] = path.get(n - 2 - i);
        }

        return ans;
    }

    private void dfs(int node) {

        Stack<Integer> st = graph.get(node);

        while (st != null && !st.isEmpty()) {

            int next = st.pop();

            dfs(next);
        }

        path.add(node);
    }
}