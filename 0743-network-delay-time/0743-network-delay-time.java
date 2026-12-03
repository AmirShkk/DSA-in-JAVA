// class pair implements Comparable<pair>{
//     int val;
//     int time;
//     pair(int val,int time){
//         this.val=val;
//         this.time=time;
//     }
//     public int compareTo(pair p){
//         return this.time-p.time;
//     }
// }
// class Solution {
//     public int networkDelayTime(int[][] times, int n, int k) {
//     List<List<pair>> adj=new ArrayList<>();
//     for(int i=0;i<n;i++){
//         adj.add(new ArrayList<>());
//     }
//     for(int i=0;i<times.length;i++){
//             int src=times[i][0];
//             int target=times[i][1];
//             int timereq=times[i][2];
//             adj.get(src-1).add(new pair(target-1,timereq));
//         }
//     int [] arr=new int[n];
//     Arrays.fill(arr,Integer.MAX_VALUE);
//     PriorityQueue<pair> hp=new PriorityQueue<>();
//     hp.add(new pair(k-1,0));
//     arr[k-1]=0;
//     while(!hp.isEmpty()){
//         pair p=hp.remove();
//         int val=p.val;
//         int time=p.time;
//         for(int i=0;i<adj.get(val).size();i++){
//             int el=adj.get(val).get(i).val;
//             int eltime=adj.get(val).get(i).time;
//             int newtime=time+eltime;
//             if(arr[el]<=newtime) continue;
//             hp.add(new pair(el,newtime));
//             arr[el]=newtime;
//         }
//     }
//     int max=Integer.MIN_VALUE;
//     for(int i=0;i<arr.length;i++){
//         if(arr[i]==Integer.MAX_VALUE) return -1;
//         max=Math.max(max,arr[i]);
//     }
//     return max;
//     }
// }
 class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
     int [] ans=new int[n];
     Arrays.fill(ans,Integer.MAX_VALUE);
     ans[k-1]=0;
     for(int i=0;i<(n-1);i++){
        for(int j=0;j<times.length;j++){
            int src=times[j][0];
            int dest=times[j][1];
            int weight=times[j][2];
            if(ans[src-1]==Integer.MAX_VALUE) continue;
            int prevweight=ans[src-1];
            int newweight=prevweight+weight;
            if(newweight<ans[dest-1]) ans[dest-1]=newweight;
        }
     }
    int max=Integer.MIN_VALUE;
    for(int i=0;i<ans.length;i++){
        if(ans[i]==Integer.MAX_VALUE) {
            System.out.println(i);
            return -1;
        }
        max=Math.max(max,ans[i]);
    }
    return max;
    }
 }