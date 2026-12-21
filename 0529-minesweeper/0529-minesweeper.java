class Solution {
    int [] di={-1, 1,  0, 0,  -1,  1, -1, 1};
    int [] dy={ 0, 0, -1, 1,  -1, -1,  1, 1};
    public void dfs(int row,int col,char [][] board,char [][] update){
        if(update[row][col]>='1' && update[row][col]<='8') {
            board[row][col]='B';
            return;
        }
        board[row][col]='B';
        for(int k=0;k<8;k++){
            int i=row+di[k];
            int j=col+dy[k];
            if(i>=0 && i<board.length && j>=0 && j<board[0].length && board[i][j]=='E'){
                dfs(i,j,board,update);
            }
        }
    }
    public char[][] updateBoard(char[][] board, int[] click) {
    if(board[click[0]][click[1]]=='M'){
        board[click[0]][click[1]]='X';
        return board;
    }
    int n=board.length;int m=board[0].length;
    char [][] update=new char[n][m];
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(board[i][j]=='M'){
                board[i][j]='M';
                for(int k=0;k<8;k++){
                  int row=i+di[k];
                  int col=j+dy[k];
                  if(row>=0 && col>=0 && row<n && col<m && board[row][col]=='E'){
                    if( update[row][col]=='\0') update[row][col]=(char)(1+'0');
                    else {
                        char ch=update[row][col];
                        char ch2=(char)((int)ch+1);
                        update[row][col]=ch2;
                    }
                  }
                }
            }
        }
    }
   
    dfs(click[0],click[1],board,update);
    for(int i=0;i<update.length;i++){
     for(int j=0;j<update[i].length;j++){
        if(update[i][j]<='8' && update[i][j]>='1' && board[i][j]=='E'){
            update[i][j]='E'
;        }
         if(update[i][j]=='\0'){
           update[i][j]=board[i][j];
         }
        }
    }
    return update;
    }
}