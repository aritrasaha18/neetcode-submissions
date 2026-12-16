class Solution {
    public boolean isValidSudoku(char[][] board) {
        int row = board.length;
        int col = board[0].length;
        List<Set<Character>> rows = new ArrayList();
        List<Set<Character>> cols = new ArrayList();
        List<Set<Character>> grids = new ArrayList();
        for(int i = 0;i<row;i++){
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            grids.add(new HashSet<>());
        }
        for(int i = 0;i<row;i++){
            for(int j = 0;j<col;j++){
                char val = board[i][j];
                if(val!='.'){
                    if(rows.get(i).contains(val)){
                        return false;
                    }
                    else{
                        rows.get(i).add(val);
                    }
                    if(cols.get(j).contains(val)){
                        return false;
                    }
                    else{
                        cols.get(j).add(val);
                    }
                    int gridIndex = (i/3)*3+(j/3);
                    if(grids.get(gridIndex).contains(val)){
                        return false;
                    }
                    else{
                        grids.get(gridIndex).add(val);
                    }
                }
            }
        }
        return true;
    }
}
