class Solution {
    int [] di={-1,1,0,0};
    int [] dy={0,0,1,-1};
    public void bfs(int row,int col,char [][] board,boolean [][] visited,boolean edge){
       if(edge){
        if(board[row][col]!='O') board[row][col]='O';
       }
       else{
        if(board[row][col]=='O') board[row][col]='X';
       }
       visited[row][col]=true;
       for(int k=0;k<4;k++){
        int i=row+di[k];
        int j=col+dy[k];
        if(i>0 && j>0 && i<board.length-1 && j<board[0].length-1 && board[i][j]=='O' && !visited[i][j]) bfs(i,j,board,visited,edge);
       }
    }
    public void solve(char[][] board) {
    int m=board.length-1;int n=board[0].length-1;
    boolean [][] visited=new boolean[m+1][n+1];
    for(int k=0;k<=n;k++){
        if(board[0][k]=='O' && !visited[0][k]){
            bfs(0,k,board,visited,true);
        }
        if(board[m][k]=='O' && !visited[m][k]){
            bfs(m,k,board,visited,true);
        }
    }   
    for(int k=1;k<m;k++){
        if(board[k][0]=='O' && !visited[k][0]){
            bfs(k,0,board,visited,true);
        }
        if(board[k][n]=='O' && !visited[k][n]){
            bfs(k,n,board,visited,true);
        }
    }
    for(int i=1;i<m;i++){
        for(int j=1;j<n;j++){
            if( board[i][j]=='O' && !visited[i][j]){
              bfs(i,j,board,visited,false);
            }
        }
    }

    }
}