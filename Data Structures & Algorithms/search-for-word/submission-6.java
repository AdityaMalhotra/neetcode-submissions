class Solution {
    public boolean exist(char[][] board, String word) {
        boolean result = false;
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                if(bfs(i,j,board,word,0)) return true;
            }
        }
        return result;
    }

    private boolean bfs(int i, int j, char[][] board,String word,int wordIndex){
        if(wordIndex >= word.length()){
            return true;
        }
        
        if(i >= board.length || j >= board[0].length || i < 0 || j < 0){
            return false;
        }
        if(board[i][j] != word.charAt(wordIndex)) return false;

        char temp = board[i][j];
        board[i][j] = '#';
        boolean result = bfs(i-1,j,board,word,wordIndex+1) || 
        bfs(i,j-1,board,word,wordIndex+1) || 
        bfs(i+1,j,board,word,wordIndex+1) || 
        bfs(i,j+1,board,word,wordIndex+1);
        board[i][j] = temp;
        return result;
    }
}
