class MinStack {

    Stack<Long> st;
    long mini = Integer.MAX_VALUE;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int value) {
        if (st.isEmpty()) {
            mini = value;
            st.push((long)value);
        } else if (value > mini)
            st.push((long)value);
        else {
            st.push((2L * value) - mini);
            mini = value;
        }
    }

    public void pop() {
        if (st.isEmpty())
            return;
        long x = st.peek();
        st.pop();
        if (x < mini)
            mini = (2L * mini) - x;
    }

    public int top() {
        if (st.isEmpty())
            return -1;
        long x = st.peek();
        return (int) (mini < x ? x : mini);
    }

    public int getMin() {
        return st.isEmpty() ? -1 : (int) mini;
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