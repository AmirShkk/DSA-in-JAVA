class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
    int [][] ans=new int[n][n];
    for(int i=0;i<ans.length;i++){
        Arrays.fill(ans[i],Integer.MAX_VALUE);
        ans[i][i]=0;
    }
    for(int i=0;i<edges.length;i++){
        int src=edges[i][0];int dest=edges[i][1];int dist=edges[i][2];
        ans[src][dest]=dist;
        ans[dest][src]=dist;
    }    
    for(int i=0;i<n;i++){
        for(int j=0;j<ans.length;j++){
             if(j==i) continue;
            for(int k=0;k<ans[j].length;k++){
                if(k==i) continue;
                if(ans[j][i]!=Integer.MAX_VALUE && ans[i][k]!=Integer.MAX_VALUE){
                  ans[j][k]=Math.min(ans[j][k],(ans[j][i]+ans[i][k]));
                }
            }
        }
    }
    int minCount=Integer.MAX_VALUE;
    int minIdx=-1;
    for(int i=0;i<ans.length;i++){
        int count=0;
        for(int j=0;j<ans[i].length;j++){
          if(i==j) continue;
          if(ans[i][j]<=distanceThreshold) count++;
        }
        if(count<=minCount){
            minCount=count;
            minIdx=i;
        }
    }
    return minIdx;
    }
}