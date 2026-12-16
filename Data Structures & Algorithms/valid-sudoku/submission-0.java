class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer,Set<Character>> rows = new HashMap<>();
        Map<Integer,Set<Character>> cols = new HashMap<>();
        Map<Integer,Set<Character>> grids = new HashMap<>();
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[i].length;j++){
                char current = board[i][j];
                if(current=='.') continue;
                int gridIndex = (i/3)*3+(j/3);
                rows.putIfAbsent(i,new HashSet<>());
                cols.putIfAbsent(j,new HashSet<>());
                grids.putIfAbsent(gridIndex,new HashSet<>());
                if (rows.get(i).contains(current) || cols.get(j).contains(current) || grids.get(gridIndex).contains(current)) {
                    return false;
                }
                rows.get(i).add(current);
                cols.get(j).add(current);
                grids.get(gridIndex).add(current);
            }
        }
        return true;
    }
}
