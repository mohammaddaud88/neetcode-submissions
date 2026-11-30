class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        boolean visited[][] = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(helper(board,word,visited,i,j,0)) return true;
            }
        }
        return false;
    }

    private boolean helper(char[][] board, String word, boolean[][] visited, int i, int j, int match) {
        if(word.length() == match) return true;
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;


        if(visited[i][j] || board[i][j] != word.charAt(match)) return false; 

        visited[i][j] = true;

        boolean check = helper(board,word,visited,i+1,j,match + 1) || helper(board,word,visited,i-1,j,match+1) || helper(board,word,visited,i,j+1,match+1) || helper(board,word,visited,i,j-1,match+1);
        visited[i][j] = false;
        return check;
    }
}