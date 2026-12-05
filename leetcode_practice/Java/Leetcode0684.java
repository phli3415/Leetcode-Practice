class Solution {
    int[] parent;

    public int find(int x){
        while(x != parent[x]){
            x = parent[x];
        }
        return x;
    }

    public boolean union(int a, int b){
        int ra = find(a);
        int rb = find(b);
        if(ra == rb){
            return false;
        }
        else{
            parent[ra] = rb;
            return true;
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        for(int i = 0; i < n+1; i++){
            parent[i] = i;
        }
        int[] last = new int[2];
        for(int[] edge : edges){
            if(!union(edge[0], edge[1])){
                last = new int[]{edge[0], edge[1]};
            }
        }

        return last;
    }
}