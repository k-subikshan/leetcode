class MinStack {

    Stack<Integer> a;
    Stack<Integer> minStack;

    public MinStack() {
        a = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int value) {
        a.push(value);

        if (minStack.isEmpty()) {
            minStack.push(value);
        } else {
            minStack.push(Math.min(value, minStack.peek()));
        }
    }

    public void pop() {
        a.pop();
        minStack.pop();
    }

    public int top() {
        return a.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}   