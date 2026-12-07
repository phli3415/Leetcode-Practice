class Solution { 
    boolean [][] mem;
    char [][] board;
    public void solve(char[][] _board) {
        mem = new boolean[_board.length][_board[0].length];
        board= _board;
        for (int i=0; i<board.length;i++){
            dfs(i,0);
            dfs(i, board[0].length-1);
        }
        for(int c=0; c<board[0].length; c++){
            dfs(0, c);
            dfs(board.length-1, c);
        }
        
        for (int r=0; r<board.length;r++){
            for(int c=0; c<board[0].length;c++){
                if(!mem[r][c]){
                    _board[r][c]='X';
                }
            }
        }
    }
    
    public void dfs(int r, int c){
        if(r<0 || r>=board.length || c<0|| c>=board[0].length){
            return;
        }
        if (mem[r][c]){
            return;
        }
        else if(board[r][c]=='X'){
            return;
        }
        
        else{
            mem[r][c]=true;
            dfs(r-1, c);
            dfs(r+1, c);
            dfs(r, c+1);
            dfs(r, c-1);
            
        }
    }
}