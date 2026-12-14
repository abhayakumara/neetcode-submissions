class MinStack {
    Deque<int[]> st;
    public MinStack() {
        st = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(st.isEmpty()) {
            st.push(new int[]{val, val});
        } else {
            st.push(new int[]{val, Math.min(val, getMin())});
        }
        
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek()[0];
    }
    
    public int getMin() {
        return st.peek()[1];
    }
}
