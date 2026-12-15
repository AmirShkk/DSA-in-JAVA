class Solution {
    public boolean recursion(int i,int j,int current,int total,int [][] grid){
        if( grid[i][j]!=current) return false;
        if(current==total) return true;
        int n=grid.length-1;
        if(grid[i][j]==7) System.out.println("hello");
        if( i>=2 && j>=1 && recursion(i-2,j-1,current+1,total,grid)) return true;
        if(i>=2 && j<n && recursion(i-2,j+1,current+1,total,grid)) return true;
        if(i<(n-1) && j>=1 && recursion(i+2,j-1,current+1,total,grid)) return true;
        if(i<(n-1) && j<n && recursion(i+2,j+1,current+1,total,grid)) return true;
        if(i>=1 && j>=2 && recursion(i-1,j-2,current+1,total,grid))return true;
        if(i>=1 && j<n-1 && recursion(i-1,j+2,current+1,total,grid)) return true;
        if(i<n && j>=2 && recursion(i+1,j-2,current+1,total,grid)) return true;
        if(i<n && j<n-1 && recursion(i+1,j+2,current+1,total,grid)) return true;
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