class Solution {
    public int numSteps(String s) {
    StringBuilder s1=new StringBuilder(s);
    int moves=0;
    while(s1.length()!=1){
        int len=s1.length()-1;
        if(s1.charAt(len)=='1'){
            int i=len;
            while(i>=0 && s1.charAt(i)!='0'){
                s1.replace(i,i+1,"0");
                i--;
            }
            System.out.println(i);
            if(i==-1) s1.insert(0,"1");
            else s1.replace(i,i+1,"1");
        }
        else{
            s1.delete(len,len+1);
        }
        moves++;
    }
    return moves;
    }
}