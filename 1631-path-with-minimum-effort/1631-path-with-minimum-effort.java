class quad implements Comparable<quad>{
    int diff;int i;int j;
    quad(int diff,int i,int j){
        this.diff=diff;
        this.i=i;
        this.j=j;
    }
    public int compareTo(quad q){
        return this.diff-q.diff;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
    PriorityQueue<quad> hp=new PriorityQueue<>();
    int n=heights.length-1;
    hp.add(new quad(0,0,0));
    int [][]max=new int[heights.length][heights[0].length];
    for(int [] el:max){
        Arrays.fill(el,Integer.MAX_VALUE);
    }
    max[0][0]=0;
    while(!hp.isEmpty()){
        quad q=hp.remove();
         int diff=q.diff;int i=q.i;int j=q.j;
         int val=heights[i][j];
         if(i==n && j==heights[i].length-1) break;
        if(diff>max[i][j] && max[i][j]!=Integer.MAX_VALUE){
             continue;
        }
        if(i<heights.length-1){
            int secondval=heights[i+1][j];
            int newdiff=Math.max(diff,Math.abs(secondval-val));
            if(newdiff<max[i+1][j]){
                hp.add(new quad(newdiff,i+1,j));
                max[i+1][j]=newdiff;
            }}
        if(j<heights[i].length-1){
            int secondval=heights[i][j+1];
            int newdiff=Math.max(diff,Math.abs(secondval-val));
            if(newdiff<max[i][j+1]){
                hp.add(new quad(newdiff,i,j+1));
                max[i][j+1]=newdiff;
            }}
        if(i>0){
            int secondval=heights[i-1][j];
            int newdiff=Math.max(diff,Math.abs(secondval-val));
            if(newdiff<max[i-1][j]){
                hp.add(new quad(newdiff,i-1,j));
                max[i-1][j]=newdiff;
            }}
        if(j>0){
            int secondval=heights[i][j-1];
            int newdiff=Math.max(diff,Math.abs(secondval-val));
            if(newdiff<max[i][j-1]){
                hp.add(new quad(newdiff,i,j-1));
                max[i][j-1]=newdiff;
            }
        }    
    }
    return max[n][heights[n].length-1];
     
    }
}