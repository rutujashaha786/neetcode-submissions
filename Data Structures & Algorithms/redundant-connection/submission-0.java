class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n+1];
        int[] size = new int[n+1];

        for(int i = 0; i <= n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        int[] res = new int[2];

        //process each edge & create components
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            unionBySize(u, v, parent, size, res);
        }
        return res;
    }

    public void unionBySize(int u, int v, int[] parent, int[] size, int[] res){
        //find ultimate parent by chaining
        int pu = findParent(u, parent);
        int pv = findParent(v, parent);

        //if parent are same, return
        if(pu == pv) {
            res[0] = u;
            res[1] = v;
            return;
        }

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
