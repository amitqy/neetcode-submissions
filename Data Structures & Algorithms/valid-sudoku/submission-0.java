class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, Set<Character>> rows = new HashMap<>();
        HashMap<Integer, Set<Character>> cols = new HashMap<>();
        HashMap<Integer, Set<Character>> sq = new HashMap<>();
        int n = board[0].length;
        int m = board.length;
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                char c = board[i][j];
                if (c == '.') {
                    continue;
                }
                int sqKey = (i/3)*3 + (j/3);
                if(rows.get(i) != null && rows.get(i).contains(c)
                || cols.get(j) != null && cols.get(j).contains(c) ||
                sq.get(sqKey) != null && sq.get(sqKey).contains(c)
                )
                return false;

                if(rows.get(i) == null)
                {
                    rows.put(i, new HashSet<>());
                }
                rows.get(i).add(c);
                if(cols.get(j) == null)
                {
                    cols.put(j, new HashSet<>());
                }
                cols.get(j).add(c);
                if(sq.get(sqKey) == null)
                {
                    sq.put(sqKey, new HashSet<>());
                }
                sq.get(sqKey).add(c);
            }
        }
        return true;
    }
}
