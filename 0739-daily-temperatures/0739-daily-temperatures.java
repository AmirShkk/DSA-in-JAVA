class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
    int [] ans=new int[temperatures.length];
    Stack<Integer> st=new Stack<>();
    int n=temperatures.length;
    st.push(n-1);
    ans[n-1]=0;
    for(int i=(n-2);i>=0;i--){
       if(temperatures[i]<temperatures[st.peek()]){
         ans[i]=(st.peek()-i);
       }
       else{
         while(!st.isEmpty() && temperatures[i]>=temperatures[st.peek()]) st.pop();
         if(st.isEmpty()) ans[i]=0;
         else ans[i]=(st.peek()-i);
       }
       st.push(i);
    }
    return ans;
    }
}