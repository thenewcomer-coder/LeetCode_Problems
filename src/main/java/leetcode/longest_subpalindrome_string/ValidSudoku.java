package leetcode.longest_subpalindrome_string;

import java.util.HashSet;

public class ValidSudoku {

    public boolean isValidSudoku(char[][] board) {
        HashSet<Integer> seen = new HashSet<>();

        for(int i = 0;i<9;i++){
            for(int j = 0;j<9;j++){
                if(board[i][j] == '.'){
                    continue;
                }
                int digit = Character.getNumericValue(board[i][j]);

                int r = i * 10 + digit;
                int c = 100 + j * 10 + digit;
                int boxIndx = (i/3) * 3 + j/3;
                int box = 200 + boxIndx*10 + digit;

                if(!seen.add(r) || !seen.add(c) || !seen.add(box)){
                    return false;
                }


            }
        }
        return true;
    }

}
