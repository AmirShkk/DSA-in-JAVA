//using recursion
// class Solution {
//     public void recursion(int []nums,List<List<Integer>> arr,List<Integer> innerarr,HashSet<Integer> hs){
//         if(nums.length==innerarr.size()){
//             ArrayList<Integer> copy=new ArrayList<>(List.copyOf(innerarr));
//             arr.add(copy);
//         }
//         for(int i=0;i<nums.length;i++){
//             if(!hs.contains(nums[i])){
//                 hs.add(nums[i]);
//                 innerarr.add(nums[i]);
//                 recursion(nums,arr,innerarr,hs);
//                 hs.remove(nums[i]);
//                 innerarr.remove(innerarr.size()-1);
//             }
//         }
//     }
//     public List<List<Integer>> permute(int[] nums) {
//     List<List<Integer>> arr=new ArrayList<>();
//     HashSet<Integer> hs=new HashSet<>();
//     recursion(nums,arr,new ArrayList<Integer>(),hs);
//     return arr;
//     }
// }
class Solution{
     public void recursion(int position,List<Integer> innerans,List<List<Integer>> ans){
       if(position==(innerans.size()-1)){
         ans.add(new ArrayList<>(List.copyOf(innerans)));
         return;


       }
       for(int i=position;i<innerans.size();i++){
           int temp=innerans.get(i);
           innerans.set(i,innerans.get(position));
           innerans.set(position,temp);
           recursion(position+1,innerans,ans);
           innerans.set(position,innerans.get(i));
           innerans.set(i,temp);
       }
     }
     public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> innerans=new ArrayList<>();
        for(int el:nums) innerans.add(el);
        recursion(0,innerans,ans);
        return ans;
     }
}