class pair implements Comparable<pair>{
    int val;double pro;
    pair(int val,double pro){
        this.val=val;
        this.pro=pro;
    }
    public int compareTo(pair p){
        return Double.compare(this.pro,p.pro);
    } 
}
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
    // adjacency list
    List<List<pair>> adj=new ArrayList<>();
    for(int i=0;i<n;i++) adj.add(new ArrayList<>());
    for(int i=0;i<edges.length;i++){
        int src=edges[i][0];int target=edges[i][1];double pro=succProb[i];
        adj.get(src).add(new pair(target,pro));
        adj.get(target).add(new pair(src,pro));
    }
    // dijkstra algorithm
    PriorityQueue<pair> hp=new PriorityQueue<>(Collections.reverseOrder());
    double [] ans=new double[n];
    for(int i=0;i<ans.length;i++) ans[i]=Double.MIN_VALUE;
    hp.add(new pair(start_node,1));
    while(!hp.isEmpty()){
        pair p=hp.remove();
        int el=p.val;double pro=p.pro;
        for(int i=0;i<adj.get(el).size();i++){
            int adjel=adj.get(el).get(i).val;double adjpro=adj.get(el).get(i).pro;
            double newpro=pro*adjpro;
            if(ans[adjel]>=newpro) continue;
            hp.add(new pair(adjel,newpro));
            ans[adjel]=newpro;
        }
    }
    if(ans[end_node]==Double.MIN_VALUE) return 0;
    return ans[end_node];

    }
}