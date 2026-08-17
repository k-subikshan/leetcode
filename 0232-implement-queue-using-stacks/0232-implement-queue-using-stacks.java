class MyQueue {
    Stack<Integer> a = new Stack<>();
    Stack<Integer> a1 = new Stack<>();

    public MyQueue() {
        
    }
    
    public void push(int x) {
        while (!a1.isEmpty()) {
            a.push(a1.pop());
        }

        a.push(x);

        while (!a.isEmpty()) {
            a1.push(a.pop());
        }
    }
    
    public int pop() {
        return a1.pop();
    }
    
    public int peek() {
        return a1.peek();
    }
    
    public boolean empty() {
        return a1.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */