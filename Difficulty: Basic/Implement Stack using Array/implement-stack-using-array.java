class myStack {

    int top = -1;
    int[] st;
    public myStack(int n) {
        // Define Data Structures
        st = new int[n];    
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return top == -1;
    }

    public boolean isFull() {
        // check if the stack is full
        return top == st.length-1;
    }

    public void push(int x) {
        // Inserts x at the top of the stack
        if(top == st.length-1) 
            return;
        st[++top] = x;
        
    }

    public void pop() {
        // Removes an element from the top of the stack
        if(top == -1) return;
        top--;
    }

    public int peek() {
        // Returns the top element of the stack
        if(top < 0)
            return -1;
        return st[top];
    }
}