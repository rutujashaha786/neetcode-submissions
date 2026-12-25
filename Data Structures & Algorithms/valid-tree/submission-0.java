class Solution {
    public boolean validTree(int n, int[][] edges) {
        
        //build graph
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[] visited = new int[n];
        boolean ans = false;
        ans = dfsCycleUndirected(graph, visited, 0, -1);
        if(ans) return false;

        for(int i = 0; i < n; i++){
            if(visited[i] == 0){
                return false;
            }
        }
        return true;
    }

    public boolean dfsCycleUndirected(List<List<Integer>> graph, int[] visited, int src, int parent){
        visited[src] = 1;
        for(int neighbor : graph.get(src)){
            if(visited[neighbor] == 0){
                if(dfsCycleUndirected(graph, visited, neighbor, src)){
                    return true;
                }
            }
            else if(neighbor != parent){
                return true;
            }
        }
        return false;
    }
}
