class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
    int balance=0;int n=gas.length;
    int start=0;int deficit=0;
    for(int i=0;i<n;i++){
      balance+=gas[i];
      if(balance>=cost[i]){
        balance-=cost[i];
      }
      else{
        deficit+=(balance-cost[i]);
        start=i+1;
        balance=0;
      }
    }
    if(balance+deficit>=0) return start;
    return -1;   
    }
}