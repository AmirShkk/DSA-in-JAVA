import java.util.*;
class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
    int[] ans=new int[nums.length-(k-1)];
    int [] freq=new int[51];
    int i=0;int j=0;int l=0;
    while(l<ans.length){
        if(nums[j]<0) freq[-nums[j]]+=1;
        if((j-i)+1==k){
            int count=0;
            for(int m=freq.length-1;m>=0;m--){
                count+=freq[m];
                if(count>=x){
                    ans[l]=-m;
                    break;
                }}
            if(nums[i]<0) freq[-nums[i]]-=1;
            i++;
            l++;
        }
        j++;
    }
    return ans;
    }
}