class Solution {
    public boolean recursion(int i,int j,int current,int total,int [][] grid){
        if(current==total) return true;
        int ele=grid[i][j];
        if( i>=2 && j>=1 && grid[i-2][j-1]==ele+1 && recursion(i-2,j-1,current+1,total,grid)) return true;
        if(i>=2 && j<grid.length-1 && grid[i-2][j+1]==ele+1 && recursion(i-2,j+1,current+1,total,grid)) return true;
        if(i<grid.length-2 && j>=1 && grid[i+2][j-1]==ele+1 && recursion(i+2,j-1,current+1,total,grid)) return true;
        if( i<grid.length-2 && j<grid.length-1 && grid[i+2][j+1]==ele+1 && recursion(i+2,j+1,current+1,total,grid)) return true;
        if(i>=1 && j>=2 && grid[i-1][j-2]==ele+1 && recursion(i-1,j-2,current+1,total,grid)){return true;}
        if(i>=1 && j<grid.length-2 && grid[i-1][j+2]==ele+1 && recursion(i-1,j+2,current+1,total,grid)) return true;
        if(i<grid.length-1 && j>=2 && grid[i+1][j-2]==ele+1 && recursion(i+1,j-2,current+1,total,grid)) return true;
        if(i<grid.length-1 && j<grid.length-2 && grid[i+1][j+2]==ele+1 && recursion(i+1,j+2,current+1,total,grid)) return true;
        return false;
}
    public boolean checkValidGrid(int[][] grid) {
    int n=grid.length*grid.length;
    // int i=0;int j=0;
    // outer:
    // while(i<grid.length){
    //     while(j<grid.length){
    //         if(grid[i][j]==0) break outer;
    //         j++;
    //     }
    //     i++;
    //     j=0;
    // }
    return recursion(0,0,0,n-1,grid);
    }
}