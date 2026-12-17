class Solution {
    static int ans;
    public void recursion(int position,int total,HashSet<Integer> hs){
        if(hs.size()==total){
            ans++;
            return;
        }
        for(int i=1;i<=total;i++){
          if(!hs.contains(i)){
            boolean poss=(i%position==0) || (position%i==0);
            if(poss){
                hs.add(i);
                recursion(position+1,total,hs);
                hs.remove(i);
            }
          }
        }
    }
    public int countArrangement(int n) {
     ans=0;
     HashSet<Integer> hs=new HashSet<>();
     recursion(1,n,hs);
     return ans;
    }
}