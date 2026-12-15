package DSA.stack;
import java.util.Stack;

public class MinStack {
    /**
     * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.

            Implement the MinStack class:

            MinStack() initializes the stack object.
            void push(int val) pushes the element val onto the stack.
            void pop() removes the element on the top of the stack.
            int top() gets the top element of the stack.
            int getMin() retrieves the minimum element in the stack.
            You must implement a solution with O(1) time complexity for each function.

            

            Example 1:

            Input
            ["MinStack","push","push","push","getMin","pop","top","getMin"]
            [[],[-2],[0],[-3],[],[],[],[]]

            Output
            [null,null,null,null,-3,null,0,-2]

            Explanation
            MinStack minStack = new MinStack();
            minStack.push(-2);
            minStack.push(0);
            minStack.push(-3);
            minStack.getMin(); // return -3
            minStack.pop();
            minStack.top();    // return 0
            minStack.getMin(); // return -2
     * 
     */
}




/*
NOTES & INTUITION (two stacks: values + running minimum):
- minStack[i] = minimum of all elements in stack[0..i]; both stacks always have
  the same size, so pop() just pops both and the previous min reappears.
- push: if val is a new min push val, else push the current min again.
- Every operation O(1); the example below shows the running mins (1 1 1 -1 -1).
- Space: O(2n) -> O(n). (Could save space by pushing to minStack only when
  val <= current min, and popping it only when the popped value == min.)
*/
// class MinStack {

//     Stack<Integer> stack = new Stack<>();
//     Stack<Integer> minStack = new Stack<>();
//     public void push(int val) {
//         if(minStack.isEmpty() || minStack.peek()>val){
//             minStack.push(val);
//         }else minStack.push(minStack.peek());
//         stack.push(val);
//     }
    
//     public void pop() {
//         minStack.pop();
//         stack.pop();

//     }
    
//     public int top() {
//         return stack.peek();
//     }
    
//     public int getMin() {
//         return minStack.peek();
//     }
// }

// Ex         1 2 3 -1 10
// minstack    1 1 1 -1 -1 

//  https://www.youtube.com/watch?v=yEbnMaBYB5w&t=6s   






//most optimal approach 
/*
NOTES & INTUITION (single stack + min variable, save old min under new min):
- Keep `min` in a variable. When pushing x <= min, first push the OLD min onto
  the stack, then update min = x and push x. The old min is "buried" right below x.
- pop: if the top equals min, popping it also means restoring the previous min,
  which is the next element -> min = stack.pop().
- `<=` (not <) is important so duplicate minimums each save their own old min.
- `stack.peek() == min` compares Integer with int -> auto-unboxing, so it's safe.
- Class is named `minStack` (lowercase) to avoid clashing with MinStack below.
- Time: O(1) per op, Space: O(n) (extra slot only when a new min is pushed).
*/

  class minStack {

Stack<Integer> stack = new Stack<>();
int min = Integer.MAX_VALUE;

public void push(int x) {
    if (x <= min) {
        stack.push(min);
        min = x;
    }
    stack.push(x);
}

public void pop() {
    if (stack.peek() == min) {
        stack.pop();
        min = stack.pop();
    } else
        stack.pop();
}

public int top() {
    return stack.peek();
}

public int getMin() {
    return min;
}
}







// most readbale approach and 2n space complexity and O(1) time complexity  



/*
NOTES & INTUITION (one stack storing pairs: value then min-so-far):
- Each push stores 2 entries: the value, then min(value, previous min) on top.
- getMin = peek() (top entry is always the current min).
- top = stack.get(size - 2) -> the actual value just below the min entry.
- pop removes both entries, so the previous pair's min is back on top.
- Same idea as the two-stack version, just interleaved into one stack.
- Note: this file also has `public class MinStack` above, so this second
  top-level MinStack has a name clash if compiled together in this file.
- Time: O(1) per op, Space: O(2n).
*/
class MinStack {
    Stack<Integer> stack;

    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int value) {
        int minval = value;

        if (!stack.isEmpty()) {
            minval = Math.min(value, stack.peek());
        }

        stack.push(value);
        stack.push(minval);
    }

    public void pop() {
        stack.pop(); // Remove minimum value
        stack.pop(); // Remove actual value
    }

    public int top() {
        return stack.get(stack.size() - 2);
    }

    public int getMin() {
        return stack.peek();
    }
}
