class Solution {
 public void recursion(String digits,String []map,String possibleCombo,int idx,List<String> ans){
   if(idx==digits.length()){
      ans.add(possibleCombo);
      return;
   }
   int currDigit=(digits.charAt(idx))-48;
   String letters=map[currDigit];
   for(int i=0;i<letters.length();i++){
     recursion(digits,map,possibleCombo+letters.charAt(i),idx+1,ans);
   }
  }
    public List<String> letterCombinations(String digits) {
    String [] map={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    List<String> ans=new ArrayList<>();
   
    recursion(digits,map,"",0,ans);
    return ans;
    }
}