class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
    
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] p : edges) {
            int course = p[0];
            int prerequisite = p[1];
            graph.get(prerequisite).add(course);
            graph.get(course).add(prerequisite);
        }

        boolean[] visited = new boolean[n];
        int ans = 0;

        for(int i = 0; i < n; i++){
            if(!visited[i] ){
                bfs(n, graph, visited, i);
                ans++;
            }
        }

        return ans;
    }

    public void bfs(int n, List<List<Integer>> graph, boolean[] visited, int start){
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(start);

        while(!q.isEmpty())
        {
            int curr = q.poll();
            visited[curr] = true;
            for(int neighbor : graph.get(curr)){
                if(!visited[neighbor]){
                    q.offer(neighbor);
                }
            }
        }
    }
}
