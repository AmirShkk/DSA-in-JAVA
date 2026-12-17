class Solution {
 public void recursion(String digits,HashMap<Integer,String> hm,String possibleCombo,int idx,List<String> ans){
   if(idx==digits.length()){
      ans.add(possibleCombo);
      return;
   }
   int currDigit=(digits.charAt(idx))-48;
   String letters=hm.get(currDigit);
   for(int i=0;i<letters.length();i++){
     recursion(digits,hm,possibleCombo+letters.charAt(i),idx+1,ans);
   }
  }
    public List<String> letterCombinations(String digits) {
    HashMap<Integer,String> hm=new HashMap<>();
    List<String> ans=new ArrayList<>();
    hm.put(2,"abc");
    hm.put(3,"def");
    hm.put(4,"ghi");
    hm.put(5,"jkl");
    hm.put(6,"mno");
    hm.put(7,"pqrs");
    hm.put(8,"tuv");
    hm.put(9,"wxyz");
    recursion(digits,hm,"",0,ans);
    return ans;
    }
}