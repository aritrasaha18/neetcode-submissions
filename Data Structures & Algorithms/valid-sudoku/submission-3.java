class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        List<Set<Character>> rows = new ArrayList();
        List<Set<Character>> cols = new ArrayList();
        List<Set<Character>> squares = new ArrayList();
        for(int i = 0;i<n;i++){
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            squares.add(new HashSet<>());
        }
        for(int r = 0;r<n;r++){
            for(int c = 0;c<n;c++){
                char val = board[r][c];
                if(val!='.'){
                    if(rows.get(r).contains(val)){
                        return false;
                    }
                    else{
                        rows.get(r).add(val);
                    }
                    if(cols.get(c).contains(val)){
                        return false;
                    }
                    else{
                        cols.get(c).add(val);
                    }
                    int gridIndex = (r/3)*3+(c/3);
                    if(squares.get(gridIndex).contains(val)){
                        return false;
                    }
                    else{
                        squares.get(gridIndex).add(val);
                    }
                }
            }
        }
        return true;
    }
}
