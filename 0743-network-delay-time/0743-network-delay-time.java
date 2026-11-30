class pair implements Comparable<pair>{
    int val;
    int dist;
    pair(int val,int dist){
        this.val=val;
        this.dist=dist;
    }
    public int compareTo(pair p){
        return this.dist-p.dist;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
    List<List<List<Integer>>> adj=new ArrayList<>();
    for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
    }
    for(int i=0;i<times.length;i++){
            int src=times[i][0];
            int target=times[i][1];
            int timereq=times[i][2];
            List<Integer> arr=new ArrayList<>();
            arr.add(target-1);arr.add(timereq);
            adj.get(src-1).add(arr);
        }
    int [] arr=new int[n];
    Arrays.fill(arr,Integer.MAX_VALUE);
    PriorityQueue<pair> hp=new PriorityQueue<>();
    hp.add(new pair(k-1,0));
    arr[k-1]=0;
    while(!hp.isEmpty()){
        pair p=hp.remove();
        int val=p.val;
        int dist=p.dist;
        for(int i=0;i<adj.get(val).size();i++){
            int el=adj.get(val).get(i).get(0);
            int eldist=adj.get(val).get(i).get(1);
            int newdist=dist+eldist;
            if(arr[el]<=newdist) continue;
            hp.add(new pair(el,newdist));
            arr[el]=newdist;
        }
    }
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==Integer.MAX_VALUE) return -1;
        max=Math.max(max,arr[i]);
    }
    return max;
    }
}