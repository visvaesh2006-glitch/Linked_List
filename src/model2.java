public class model2 {

    static void main(String[] args) {

        char[][] board = {{'A','B','C'},
                          {'B','A','B'},
                          {'C','B','A'}};
        String word = "ABCBA";

        System.out.println(exist(board,word));
    }


    public static boolean exist(char[][] board, String word) {

        for (int row = 0; row < board.length  ; row++) {
            for (int col = 0; col < board[0].length ; col++) {
                if(board[row][col] == word.charAt(0)){
                    String pro = new String();
                    String up = word;
                    boolean ans = helper(pro,up,board,row,col,word);
                    if(ans){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static boolean helper(String pro, String up, char[][] board, int row, int col,String word) {

        boolean ans = false;

        if(up.length()==1 && up.charAt(0) == word.charAt(word.length()-1)){
            ans = true;
            return ans;
        }

        char back = board[row][col];

        if(board[row][col] == '0'){
            board[row][col] = back;
            return ans;
        }

        board[row][col] = '0';

        if(row<board.length-1 && board[row+1][col] == up.charAt(1)) {
            ans = ans || helper(pro + up.charAt(0),up.substring(1),board,row+1,col,word);
        }

        if(col<board[0].length-1 && board[row][col+1] == up.charAt(1)) {
            ans = ans ||helper(pro + up.charAt(0),up.substring(1),board,row,col+1,word);
        }

        if(row>0 && board[row-1][col] == up.charAt(1)) {
            ans = ans ||helper(pro + up.charAt(0),up.substring(1),board,row-1,col,word);
        }

        if(col>0 && board[row][col-1] == up.charAt(1)) {
            ans = ans || helper(pro + up.charAt(0), up.substring(1), board, row , col-1,word);
        }
        board[row][col] = back;
        return ans;
    }
}
