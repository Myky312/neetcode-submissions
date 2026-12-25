class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Проверяем отсутствие циклов
        for (int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];

            if (bfs(graph, x, y)) {
                return false;
            }

            graph.get(x).add(y);
            graph.get(y).add(x);
        }

        // Проверяем связность графа
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];

        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();

            for (int neighbor : graph.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }

        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;
    }

    private boolean bfs(List<List<Integer>> graph,
                        int start, int target) {

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.size()];

        q.offer(start);
        visited[start] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();

            if (curr == target) {
                return true;
            }

            for (int neighbor : graph.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }

        return false;
    }
}