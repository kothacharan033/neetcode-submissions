class MinStack {
    public static Stack<Integer> stk;

    public static Stack<Integer> minStack;

    public static ArrayDeque<Integer> deque = new ArrayDeque<>();

    public static int min = Integer.MAX_VALUE;

    public static int prev_min = 0;

    public MinStack() {
        stk = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stk.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        if(stk.isEmpty()) return;
        int top = stk.pop();
        if (top == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        return stk.peek();
    }

    public int getMin() {

        return minStack.peek();
    }
}
