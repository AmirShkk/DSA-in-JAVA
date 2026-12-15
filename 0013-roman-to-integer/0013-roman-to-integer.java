class Solution {
    public int romanToInt(String s) {
    HashMap<Character,Integer> hm=new HashMap<>();
    int num=0;
    hm.put('I',1);hm.put('V',5);hm.put('X',10);hm.put('L',50);hm.put('C',100);hm.put('D',500);
    hm.put('M',1000);
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        int val=hm.get(ch);
        if(i<s.length()-1){
            char ch2=s.charAt(i+1);
            int val2=hm.get(ch2);
            if(val2>val){
                num+=(val2-val);
                i++;
                continue;
            }
        }
        num+=val;
    }  
    return num;
    }
}