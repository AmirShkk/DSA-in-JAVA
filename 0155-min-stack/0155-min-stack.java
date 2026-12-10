class MinStack {
    Stack<Long> st;
    long min=Long.MAX_VALUE;
    public MinStack() {
        st=new Stack<>();
    }
    public void push(int value) {
      long val=(long)value;
      if(st.isEmpty()){
        st.push(val);
        min=val;
        return;
      }
      if(val<min){
        long ele=val;
        val=(val)+(val-min);
        st.push(val);
        min=ele;
      }
      else st.push(val);
    }
    public void pop() {
        if(st.isEmpty()) return;
        if(st.peek()<min){
            min=2*min-st.peek();
        }
        st.pop();
    }
    
    public int top() {
        if(st.peek()<min){
            return (int)min;
        }
        long a=st.peek();
        return (int)a;
    }
    public int getMin() {
     return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */