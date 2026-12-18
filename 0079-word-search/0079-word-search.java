class Solution {
    int [] di={-1,1,0,0};
    int [] dy={0,0,-1,1};
    public boolean recursion(int row,int col,int idx,String word,char [][] board,boolean [] visited){
        if(idx==word.length()-1) return true;
        visited[(row*board[0].length)+col]=true;
        for(int k=0;k<4;k++){
         int i=row+di[k];
         int j=col+dy[k];
         if(j>=0 && j<board[0].length && i>=0 && i<board.length && board[i][j]==word.charAt(idx+1)){
             if(!visited[(i*board[0].length)+j] && recursion(i,j,idx+1,word,board,visited)) return true;
            }
        }
        visited[(row*board[0].length)+col]=false;
        return false;
    }
    public boolean exist(char[][] board, String word) {
    char  firstLetter=word.charAt(0);
    int n=board.length;int m=board[0].length;
    boolean [] visited=new boolean[(n*m)];
    for(int i=0;i<board.length;i++){
        for(int  j=0;j<board[i].length;j++){
            if(board[i][j]==firstLetter){
                if(recursion(i,j,0,word,board,visited)) return true;
            }
        }
    }
    return false;  
    }
}