class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] parent = new int[n];
        int[] size = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        //process each edge & create components
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            unionBySize(u, v, parent, size);
        }

        //Calculate ask
        int res = 0;
        for(int i = 0; i < n; i++){
            if(parent[i] == i){
                res++;
            }
        }
        return res;
    }

    public void unionBySize(int u, int v, int[] parent, int[] size){
        //find ultimate parent by chaining
        int pu = findParent(u, parent);
        int pv = findParent(v, parent);

        //if parent are same, return
        if(pu == pv) return;

        //get size of parents
        int puSize = size[pu];
        int pvSize = size[pv];

        //connect smaller component to larger & update size of parent
        if(puSize < pvSize){
            parent[pu] = pv;
            size[pv] = size[pv] + size[pu];
        }
        else{
            parent[pv] = pu;
            size[pu] = size[pu] + size[pv];
        }

    }

    public int findParent(int node, int[] parent){
        if(node == parent[node]){
            return node;
        }
        int ultimateParent = findParent(parent[node], parent);
        parent[node] = ultimateParent;
        return ultimateParent;
    }
}
