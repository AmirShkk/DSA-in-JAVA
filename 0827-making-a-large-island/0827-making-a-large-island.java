class Solution {
    static int [] size;
    static int [] parentarr;
    public int find(int element){
        if(element==parentarr[element]) return element;
        int leader=find(parentarr[element]);
        parentarr[element]=leader;
        return leader;
    }
    public void union(int element1,int element2){
        int leader1=find(element1);
        int leader2=find(element2);
        if(leader1==leader2) return;
        if(size[leader1]>=size[leader2]){
            parentarr[leader2]=leader1;
            size[leader1]+=size[leader2];
        }
        else{
            parentarr[leader1]=leader2;
            size[leader2]+=size[leader1];
        }
    }
    public int largestIsland(int[][] grid) {
     int n=grid.length;
     parentarr=new int[n*n];
     size=new int[n*n];
     for(int i=0;i<size.length;i++){
        parentarr[i]=i;
        size[i]=1;
     }
     for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid.length;j++){
            int ele=(i*n)+j;
            if(grid[i][j]==0) continue;
            if(i>0 && grid[i-1][j]==1){
                int ele2=((i-1)*n)+j;
                union(ele,ele2);
            }
            if(j>0 && grid[i][j-1]==1){
                int ele2=(i*n)+(j-1);
                union(ele,ele2);
            }
            if(i<(n-1)&& grid[i+1][j]==1){
                int ele2=((i+1)*n)+j;
                union(ele,ele2);
            }
            if(j<(n-1) && grid[i][j+1]==1){
                int ele2=(i*n)+(j+1);
                union(ele,ele2);
            }
        }
     }
    int maxarea=Integer.MIN_VALUE;
    for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid.length;j++){
            int area=1;
            int ele=grid[i][j];
            int leader1=-1;
            int leader2=-1;
            int leader3=-1;
            int leader4=-1;
            if(ele==1) continue;
            else{
                if(i>0 && grid[i-1][j]==1){
                    leader1=find(((i-1)*n)+j);
                    area+=size[leader1];
                }
                if(j>0 && grid[i][j-1]==1){
                    leader2=find((i*n)+(j-1));
                    if(leader1!=leader2) area+=size[leader2];
                    System.out.print(area);
                }
                if(i<(n-1) && grid[i+1][j]==1){
                     leader3=find(((i+1)*n)+j);
                     System.out.print(area);
                    if(leader3!=leader1 && leader3!=leader2) {
                        area+=size[leader3];   
                        System.out.print(area);
                        System.out.println();
                }
                }
                if(j<(n-1) && grid[i][j+1]==1){
                   leader4=find((i*n)+j+1);
                   if(leader4!=leader1 && leader4!=leader2 && leader4!=leader3) area+=size[leader4];
                }
            }
            maxarea=Math.max(area,maxarea);
        }
        }
    if(maxarea==Integer.MIN_VALUE) return n*n;
    return maxarea;
    }
}