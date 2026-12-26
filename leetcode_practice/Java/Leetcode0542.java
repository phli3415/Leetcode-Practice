class Grid{
    int r;
    int c;
    
    public Grid(int r, int c){
        this.r = r;
        this.c = c;
    }
}
class Solution {
    
    public int[][] updateMatrix(int[][] mat) {
        int r = mat.length;
        int c = mat[0].length;
        int[][] res = new int[r][c];
        boolean [][] seen = new boolean[r][c];
        Queue <Grid> queue = new ArrayDeque<>();

        int[][] dirs = {{0,1}, {0, -1}, {1, 0}, {-1, 0}};

        for(int row = 0; row < r; row++){
            for(int col = 0; col < c; col++){
                if(mat[row][col] == 0){
                    seen[row][col] = true;
                    queue.add(new Grid(row, col));
                }
            }
        }

        int count = 0;
        while(!queue.isEmpty()){
            for(int i = queue.size(); i>0; i--){
                Grid grid = queue.poll();

                res[grid.r][grid.c] = count;

                int[] loc = new int[]{grid.r, grid.c};
                for(int[] dir: dirs){
                    int row = loc[0] + dir[0];
                    int col = loc[1] + dir[1];
                    if(row<0 || row>=r || col<0 || col>=c || seen[row][col]){
                        continue;
                    }
                    queue.add(new Grid(row, col));
                    seen[row][col] = true;
                }
            }
            count++;
        }

        return res;

    }
}