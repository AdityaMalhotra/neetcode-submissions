class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[i].length;j++){
                if(dfs(i,j,board,word,0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int i , int j, char[][] board, String word, int wordIndex){
        if(wordIndex >= word.length()){
            return true;
        }
        if(i >= board.length || j >= board[0].length || i < 0 || j < 0){
            return false;
        }

        if(board[i][j] == word.charAt(wordIndex)){
            char temp = board[i][j];
            board[i][j] = '#';

            boolean result = dfs(i+1,j,board,word,wordIndex+1) || 
            dfs(i,j+1,board,word,wordIndex+1) || 
            dfs(i-1,j,board,word,wordIndex+1) || 
            dfs(i,j-1,board,word,wordIndex+1); 
            
            board[i][j] = temp;
            return result;
        }

        return false;
    }
}
