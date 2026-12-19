//brute force
// class Solution {
//     public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
//     int maximizedCapital=0;
//     for(int j=1;j<=k;j++){
//      int maxProfit=Integer.MIN_VALUE;
//      int maxIdx=-1;
//      for(int i=0;i<capital.length;i++){
//         if(capital[i]<=w && capital[i]!=-1){
//             if(profits[i]>maxProfit){
//                 maxProfit=profits[i];
//                 maxIdx=i;
//             }
//         }
//      }
//         if(maxIdx==-1) return w;
//         w=w+profits[maxIdx];
//         capital[maxIdx]=-1;
//      }
//     return w;
//     }
// }
class pair implements Comparable<pair>{
    int capital;int profit;
    pair(int capital,int profit){
        this.capital=capital;
        this.profit=profit;
    }
    public int compareTo(pair p){
        return Integer.compare(this.capital,p.capital);
    }
}
class Solution{
    public int findMaximizedCapital(int k,int w,int [] profits,int [] capital){
    pair [] arr=new pair[profits.length];
    for(int i=0;i<capital.length;i++){
        arr[i]=new pair(capital[i],profits[i]);
    }
    Arrays.sort(arr);
    System.out.println(arr[0].capital);
    PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
    int i=0;
    while(k!=0 && i<arr.length){
      if(arr[i].capital>w){
        if(!pq.isEmpty()) {
            k--;
            w+=pq.remove();
        }
        else return w; 
      }
      while( i<arr.length &&  arr[i].capital<=w){
         pq.add(arr[i].profit);
         i++;
       }
    }
    while(k!=0 && !pq.isEmpty()){
        w+=pq.remove();
        k--;
    }
    return w;
    }
}