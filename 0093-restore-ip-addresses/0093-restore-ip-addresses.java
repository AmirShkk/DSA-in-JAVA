class Solution {
   public void recursion(List<List<String>> ans,List<String> innerans,String s,int idx){
       if(innerans.size()==4){
        if(idx>=s.length()) ans.add(List.copyOf(innerans));
        return;
       }
      for(int i=1;(i<=3 && (idx+i)<=s.length());i++){
          StringBuilder str=new StringBuilder(s.substring(idx,idx+i));
          if( (Integer.parseInt(str.toString())>255) || (str.length()>1 && str.charAt(0)=='0') )return;
          innerans.add(str.toString());
          recursion(ans,innerans,s,idx+i);
          innerans.remove(innerans.size()-1);
      }}
    public List<String> restoreIpAddresses(String s) {
    int n=s.length();
    List<List<String>> ans=new ArrayList<>();
     List<String> innerans=new ArrayList<>();
    if(n<4 || n>12) return innerans;
    recursion(ans,innerans,s,0);
    String combine ="";
    for(int i=0;i<ans.size();i++){
        for(int j=0;j<4;j++){
            combine+=ans.get(i).get(j);
            if(j!=3) combine+=".";
        }
        innerans.add(combine);
        combine="";
    }
    return innerans;
    }
}