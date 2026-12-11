class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    TreeMap<Integer,Integer> hm=new TreeMap<>(Collections.reverseOrder());
    int [] ans=new int[nums.length-(k-1)];
    int i=0;int j=0;int l=0;
    while(j<nums.length){
        if(hm.containsKey(nums[j])) hm.put(nums[j],hm.get(nums[j])+1);
        else hm.put(nums[j],1);
        if((j-i)+1==k){
            ans[l++]=hm.firstKey();
            if(hm.get(nums[i])==1) hm.remove(nums[i]);
            else hm.put(nums[i],hm.get(nums[i])-1);
            i++;
        }
        j++;
    }    
    return ans;
    }
}