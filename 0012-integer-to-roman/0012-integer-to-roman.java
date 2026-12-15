class pair{
    char first;char second;
    pair(char first,char second){
        this.first=first;
        this.second=second;
    }}
class Solution {
    public String intToRoman(int num) {
    HashMap<Integer,pair> hm=new HashMap<>();
    hm.put(1,new pair('I','V'));
    hm.put(10,new pair('X','L'));
    hm.put(100,new pair('C','D'));
    hm.put(1000,new pair('M','\0'));
    int digitPlace=1;
    StringBuilder ans=new StringBuilder();
    while(num>0){
        int digitNo=num%10;
        char ch=hm.get(digitPlace).first;
        if(digitNo<=4){
            if(digitNo==4){
                char next=hm.get(digitPlace).second;
                ans.append(next);ans.append(ch);
            }
            else {
                char ch2=hm.get(digitPlace).second;
                StringBuilder str=new StringBuilder();
                for(int i=0;i<digitNo;i++) str.append(ch);
                ans.append(str);
            }}
        else{
            if(digitNo==9){
                char curr=hm.get(digitPlace*10).first;
                ans.append(curr);ans.append(ch);
            }
            else{
                char ch2=hm.get(digitPlace).second;
                StringBuilder str=new StringBuilder();
                for(int i=0;i<(digitNo%5);i++) str.append(ch);
                str.append(ch2);
                ans.append(str);
            }
        }
        num=num/10;
        digitPlace=digitPlace*10;
    }    
    ans.reverse();
    return ans.toString();
    }
}