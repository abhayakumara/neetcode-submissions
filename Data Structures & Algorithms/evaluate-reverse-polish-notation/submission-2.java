class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();

        for(String val : tokens) {
            if(!val.equals("+") && !val.equals("-") && !val.equals("*") && !val.equals("/")) {
                int num = Integer.parseInt(val);
                st.push(num);
            } else {
                if(val.equals("+")) {
                    int top = st.pop();
                    int secTop = st.pop();
                    st.push(top+secTop);
                } else if( val.equals("*")) {
                    st.push(st.pop() * st.pop());
                } else if(val.equals("-")) {
                    int top = st.pop();
                    int secTop = st.pop();
                    st.push(secTop - top);
                } else {
                    int top = st.pop();
                    int secTop = st.pop();
                    st.push(secTop/top);
                }
            }
        }
        return st.pop();
    }
}
