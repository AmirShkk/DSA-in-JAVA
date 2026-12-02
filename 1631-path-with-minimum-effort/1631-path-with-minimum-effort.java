class quad implements Comparable<quad>{
    int maxeffort;int row;int col;
    quad(int maxeffort,int row,int col){
        this.maxeffort=maxeffort;
        this.row=row;
        this.col=col;
    }
    public int compareTo(quad q){
        return this.maxeffort-q.maxeffort;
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
    int []r={-1,0,1,0};
    int [] c={0,-1,0,1};
    while(!hp.isEmpty()){
        System.out.println(hp.peek().row);
        quad q=hp.remove();
         int maxeffort=q.maxeffort;int row=q.row;int col=q.col;
         int val=heights[row][col];
         if(row==n && col==heights[row].length-1) break;
         if(maxeffort>max[row][col] && max[row][col]!=Integer.MAX_VALUE) continue;
         for(int i=0;i<=3;i++){
            int newRow=row+r[i];
            int newCol=col+c[i];
            if(newCol<0 || newRow<0 || newCol==heights[row].length || newRow==n+1) continue;
            int e=Math.abs(val-heights[newRow][newCol]);
            int neweffort=Math.max(e,maxeffort);
            if(neweffort<max[newRow][newCol]){
                hp.add(new quad(neweffort,newRow,newCol));
                max[newRow][newCol]=neweffort;
            }}    
    }
    return max[n][heights[n].length-1];
     
    }
}