class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> dq=new ArrayDeque<>();
    int [] ans=new int[nums.length-(k-1)];
    int i=0;
    while(i<(k-1)){
        int ele=nums[i];
        while(!dq.isEmpty() && nums[dq.getLast()]<=ele) dq.pollLast();
        dq.offerLast(i);
        i++;
    }
    int l=0;
    while(l<ans.length){
        int ele=nums[i];
        while(!dq.isEmpty() && nums[dq.getLast()]<=ele) dq.pollLast();
        dq.offerLast(i);
        // max in sliding window
        ans[l]=nums[dq.getFirst()];
        //
        if(!dq.isEmpty() && dq.getFirst()==l) dq.pollFirst();
        l++;
        i++;
        }
    return ans;
    }
}