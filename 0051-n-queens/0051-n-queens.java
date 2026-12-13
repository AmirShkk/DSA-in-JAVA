class Solution {
    public boolean safePlace(int currentRow,int currentCol,int total,char [][] chessBoard){
        for(int i=currentRow-1;i>=0;i--){
            if(chessBoard[i][currentCol]=='Q') return false;
        }
        for(int i=currentRow-1,j=currentCol-1;i>=0 && j>=0;j--,i--){
            if(chessBoard[i][j]=='Q') return false;
        }
        for(int i=currentRow-1,j=currentCol+1;i>=0 && j<total;i--,j++){
            if(chessBoard[i][j]=='Q') return false;
        }
        return true;
    }
    public void possiblePlaceInIRow(int currentRow,int total,char [][] chessBoard,List<List<String>> ans){
    if(currentRow==total){
       List<String> innerans=new ArrayList<>();
       for(int i=0;i<chessBoard.length;i++){
        innerans.add(new String(chessBoard[i]));
       }
       ans.add(innerans);
       return;
    }
    for(int i=0;i<chessBoard[currentRow].length;i++){
        boolean safePlace=safePlace(currentRow,i,total,chessBoard);
        if(safePlace){
            chessBoard[currentRow][i]='Q';
            possiblePlaceInIRow(currentRow+1,total,chessBoard,ans);
            chessBoard[currentRow][i]='.';
        }
    }
}
    public List<List<String>> solveNQueens(int n) {
     char [][] chessBoard=new char[n][n];
     for(int i=0;i<chessBoard.length;i++){
        Arrays.fill(chessBoard[i],'.');
     }
     List<List<String>> ans=new ArrayList<>(); 
     possiblePlaceInIRow(0,n,chessBoard,ans);
     return ans;
    }
}