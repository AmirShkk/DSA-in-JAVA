class Solution {
    public void recursion(int position,List<Integer> nums,int target,List<Integer> innerans,List<List<Integer>> ans,int sum){
     if(sum==target){
        ans.add(List.copyOf(innerans));
        return;
     }
     for(int i=position;i<nums.size();i++){
        int el=nums.get(i);
        if(sum+el<=target){
            innerans.add(el);
            recursion(i,nums,target,innerans,ans,sum+el);
            innerans.remove(innerans.size()-1);
        }
     }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> nums=new ArrayList<>();
    List<Integer> innerans=new ArrayList<>();
    for(int el:candidates) nums.add(el);
    recursion(0,nums,target,innerans,ans,0);  
    return ans; 
    }
}