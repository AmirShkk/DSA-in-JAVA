import java.util.*;
class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
    int[] ans=new int[nums.length-(k-1)];
    SortedMap<Integer,Integer> hm=new TreeMap<>();
    int i=0;int j=0;int l=0;
    while(l<ans.length){
        if(nums[j]<0) {
           if(hm.containsKey(nums[j])) hm.put(nums[j],hm.get(nums[j])+1);
           else  hm.put(nums[j],1);
        }
        if((j-i)+1==k){
            int count=0;
            for(int el:hm.keySet()){
               count+=hm.get(el);
               if(count>=x){
                ans[l]=el;
                break;
               }}
            if(hm.containsKey(nums[i])) {
                int freq=hm.remove(nums[i]);
                freq--;
                if(freq!=0)hm.put(nums[i],freq);
            }
            l++;
            i++;
        }
        j++;
    }
    return ans;
    }
}