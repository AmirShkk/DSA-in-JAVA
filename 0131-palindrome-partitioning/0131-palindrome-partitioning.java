class Solution {
    public boolean isPallindrome(int strt,int end,String s){
        while(strt<=end){
            if(s.charAt(strt)!=s.charAt(end)){
              return false;
            }
            strt++;
            end--;
        }
        return true;
    }
    public void recursion(String s,List<String> innerans,List<List<String>> ans,int position){
      if(position>=s.length()){
        ans.add(List.copyOf(innerans));
        return;
      }
      for(int i=position;i<s.length();i++){
        if(isPallindrome(position,i,s)){
            innerans.add(s.substring(position,i+1));
            recursion(s,innerans,ans,i+1);
            innerans.remove(innerans.size()-1);
        }
      }
    }
    public List<List<String>> partition(String s) {
    List<List<String>> ans=new ArrayList<>();
    List<String> innerans=new ArrayList<>();
    recursion(s,innerans,ans,0);
    return ans;   
    }
}