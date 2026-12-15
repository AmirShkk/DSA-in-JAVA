class Solution {
  static int [] di={-2,-2,2,2,-1,-1,1,1};
  static int [] dy={-1,1,1,-1,-2,2,2,-2};
 public boolean recursion(int i,int j,int current,int total,int [][] grid){
    if( grid[i][j]!=current) return false;
    if(current==total) return true;
    int n=grid.length;
    for(int k=0;k<8;k++){
         int newi=i+di[k];int newj=j+dy[k];
         if( newi>=0 && newi<n && newj>=0 && newj<n && recursion(newi,newj,current+1,total,grid)) return true;
    }
        // if( i>=2  && j>=1  && recursion(i-2,j-1,current+1,total,grid)) return true;
        // if( i>=2  && j<n   && recursion(i-2,j+1,current+1,total,grid)) return true;
        // if( i<n-1 && j>=1  && recursion(i+2,j-1,current+1,total,grid)) return true;
        // if( i<n-1 && j<n   && recursion(i+2,j+1,current+1,total,grid)) return true;
        // if( i>=1  && j>=2  && recursion(i-1,j-2,current+1,total,grid))return true;
        // if( i>=1  && j<n-1 && recursion(i-1,j+2,current+1,total,grid)) return true;
        // if( i<n `  && j>=2  && recursion(i+1,j-2,current+1,total,grid)) return true;
        // if( i<n   && j<n-1 && recursion(i+1,j+2,current+1,total,grid)) return true;
        return false;
}
    public boolean checkValidGrid(int[][] grid) {
    int n=grid.length*grid.length;
    return recursion(0,0,0,n-1,grid);
    }
}