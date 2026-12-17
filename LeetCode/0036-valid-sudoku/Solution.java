import java.util.HashSet;
class Solution {
    public boolean isValidSudoku(char[][] board) {
        //logic for check the box
        int r=board.length;
        int c=r;
        int a=0;
        int b;
        for (int m=0;m<c;m=m+3){
        for (int k=0;k<c;k=k+3){
            b=k;
            a=m;
            HashSet<Character> h=new HashSet<>();
            for (int i=a;i<a+r/3;i++){
                for (int j=b;j<b+c/3;j++){
                    if (board[i][j]=='.') continue;
                    else if (h.contains(board[i][j])){
                        return false;
                    }
                    
                    else h.add(board[i][j]);
                }
            }
        }
        }
        //check for row and columns 
        //check for row
        for (int i=0;i<r;i++){
            HashSet<Character> h=new HashSet<>();
            for (int j=0;j<r;j++){
                if (board[i][j] == '.') continue;
                if (h.contains(board[i][j])) return false;
                else h.add(board[i][j]);
            }
        }
        //check for column
        for (int i=0;i<r;i++){
            HashSet<Character> h=new HashSet<>();
            for (int j=0;j<r;j++){
                if (board[j][i] == '.') continue;
                if (h.contains(board[j][i])) return false;
                else h.add(board[j][i]);
            }
        }
        return true;
    }
}