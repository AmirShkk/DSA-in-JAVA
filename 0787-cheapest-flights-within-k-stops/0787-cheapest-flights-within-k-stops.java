class triplet implements Comparable<triplet>{
    int city;
    int totalsteptaken;
    int totalcost;
    triplet(int city,int totalsteptaken,int totalcost){
        this.city=city;
        this.totalsteptaken=totalsteptaken;
        this.totalcost=totalcost;
    } 
    public int compareTo(triplet t){
        return this.totalsteptaken-t.totalsteptaken;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
    List<List<List<Integer>>> adjlist=new ArrayList<>();
    int [] cost=new int[n];
    for(int i=0;i<n;i++) adjlist.add(new ArrayList<>());    
    for(int i=0;i<flights.length;i++){
        int strt=flights[i][0];
        int end=flights[i][1];
        int price=flights[i][2];
        List<Integer> innerlist=new ArrayList<>();
        innerlist.add(end);innerlist.add(price);
        adjlist.get(strt).add(innerlist);
    }
    PriorityQueue<triplet> hp=new PriorityQueue<>();
    hp.add(new triplet(src,0,0));
    Arrays.fill(cost,Integer.MAX_VALUE);
    cost[src]=0;
    while(!hp.isEmpty()){
        triplet t=hp.remove();
        int city=t.city;int totalsteptaken=t.totalsteptaken;int totalcost=t.totalcost;
        if(totalsteptaken==k+1) continue;
        for(int i=0;i<adjlist.get(city).size();i++){
            int possdst=adjlist.get(city).get(i).get(0);
            int costfromsrctopossdest=adjlist.get(city).get(i).get(1);
            if((costfromsrctopossdest+totalcost)<cost[possdst]){
              hp.add(new triplet(possdst,totalsteptaken+1,totalcost+costfromsrctopossdest));
              cost[possdst]=costfromsrctopossdest+totalcost;
        }}
    }
    if(cost[dst]==Integer.MAX_VALUE) return -1;
    return cost[dst];
}
}