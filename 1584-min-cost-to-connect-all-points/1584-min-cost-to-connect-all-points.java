class triplet implements Comparable<triplet>{
    int point ;int parent;int dist;
    triplet(int point ,int parent,int dist){
        this.point=point;
        this.parent=parent;
        this.dist=dist;
    }
    public int compareTo(triplet t){
        if(this.dist==t.dist) return this.point-t.point;
        return this.dist-t.dist;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
    PriorityQueue<triplet> hp=new PriorityQueue<>();
    int sum=0;
    int visitedcount=0;
    boolean [] visited=new boolean[points.length];
    hp.add(new triplet(0,-1,0));
    while(!hp.isEmpty()){
        if(visitedcount==points.length) break;
        triplet t=hp.remove();
        int point=t.point;int parent=t.parent;int dist=t.dist;
        if(visited[point]) continue;
        visited[point]=true;
        visitedcount++;
        sum+=dist;
        int xcord=points[point][0];int ycord=points[point][1];
        for(int i=0;i<points.length;i++){
            if(visited[i]) continue;
            int x1cord=points[i][0];int y1cord=points[i][1];
            int possdist=Math.abs(xcord-x1cord)+Math.abs(ycord-y1cord);
            hp.add(new triplet(i,point,possdist));
        }
    }
    return sum;

    }
}