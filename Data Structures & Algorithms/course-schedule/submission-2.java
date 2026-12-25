class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //Build graph : 0->1
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            graph.get(u).add(v);
        }

        int[] visited = new int[numCourses];
        int[] pathVisited = new int[numCourses];
        boolean ans = false;

        for(int i = 0; i < numCourses; i++){
            if(visited[i] == 0){
                ans = dfsCycle(graph, i, visited, pathVisited);
                if(ans) return !ans;
            }
        }

        return !ans;
    }

    public boolean dfsCycle(List<List<Integer>> graph, int src, int[] visited, int[] pathVisited){
        visited[src] = 1;
        pathVisited[src] = 1;
        for(int neighbor : graph.get(src)){
            if(visited[neighbor] == 0){
                if(dfsCycle(graph, neighbor, visited, pathVisited)){
                    return true;
                }
            }else if(pathVisited[neighbor] == 1){
                return true;
            }
        }
        pathVisited[src] = 0;
        return false;
    }


}
