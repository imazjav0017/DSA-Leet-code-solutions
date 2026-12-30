class Solution {
    List<List<String>>res=new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][]board=new char[n][n];
        for(char[]b:board){
            Arrays.fill(b,'.');
        }
        Set<Integer>cols=new HashSet<>();
        Set<Integer>diag=new HashSet<>();
        Set<Integer>diag2=new HashSet<>();
        backtrack(board,0,cols,diag,diag2);
        return res;
    }
    void backtrack(char[][]board,int row,Set<Integer>cols, Set<Integer>diag1, Set<Integer>diag2){
        if(row==board.length){
            List<String>rows=new ArrayList<>();
            for(char[]boardRow:board){
                rows.add(new String(boardRow));
            }
            res.add(rows);
            return;
        }
        for(int c=0;c<board.length;c++){
            if(cols.contains(c) || diag1.contains(row+c) || diag2.contains(row-c))
                continue;
            cols.add(c);
            diag1.add(row+c);
            diag2.add(row-c);
            board[row][c]='Q';
            backtrack(board,row+1,cols,diag1,diag2);
            cols.remove(c);
            diag1.remove(row+c);
            diag2.remove(row-c);
            board[row][c]='.';
        }
    }
}