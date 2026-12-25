class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        //Build graph : 0->1 : [1, 0]
        List<List<Integer>> graph = new ArrayList<>();
        int[] visitedInDegree = new int[numCourses];

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < prerequisites.length; i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            graph.get(v).add(u); // IMP
            visitedInDegree[u]++;
        }

        int[] res = new int[numCourses];

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < numCourses; i++){
            if(visitedInDegree[i] == 0){
                q.add(i);
            }
        }

        int m = 0;

        while(!q.isEmpty()){
            //remove
            int parent = q.remove();
            res[m] = parent;
            m++;

            for(int neighbor : graph.get(parent)){
                visitedInDegree[neighbor]--;
                if(visitedInDegree[neighbor] == 0){
                    q.add(neighbor);
                }
            }

        }

        if(m != numCourses){
            return new int[0];
        }
        return res;
        
    }

}