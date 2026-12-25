class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //Build graph : 0->1 : [1, 0]
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            graph.get(v).add(u);
        }

        Stack<Integer> st = new Stack<>();
        int[] visited = new int[numCourses];
        int[] pathVisited = new int[numCourses];
        boolean ans = false;

        for(int i = 0; i < numCourses; i++){
            if(visited[i] == 0){
                ans = dfsCycle(graph, i, visited, pathVisited, st);
                if(ans) return new int[]{};
            }
        }
        int[] res = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            res[i] = st.pop();
        }

        return res;
    }

    public boolean dfsCycle(List<List<Integer>> graph, int src, int[] visited, int[] pathVisited, Stack<Integer> st){
        visited[src] = 1;
        pathVisited[src] = 1;
        for(int neighbor : graph.get(src)){
            if(visited[neighbor] == 0){
                if(dfsCycle(graph, neighbor, visited, pathVisited, st)){
                    return true;
                }
            }else if(pathVisited[neighbor] == 1){
                return true;
            }
        }
        pathVisited[src] = 0;
        st.push(src);
        return false;
    }
}