class Solution {
    int[] parent;
    public int findParent(int index){
        while(index != parent[index]){
            index = parent[index];
        }
        return index;
    }

    public boolean join(int a, int b){
        int aP = findParent(a);
        int bP = findParent(b);

        boolean joined = aP == bP;
        parent[aP] = bP;
        return joined;
    }


    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        parent = new int[isConnected.length + 1];
        for(int i = 0; i <= isConnected.length; i++){
            parent[i] = i;
        }

        for(int i = 0; i < isConnected.length; i++){
            for(int j = 0; j < isConnected.length; j++){
                if(isConnected[i][j] == 1){
                    if(!join(i, j)){
                        count++;
                    }
                }
            }
        }

        return isConnected.length - count;
    }
}