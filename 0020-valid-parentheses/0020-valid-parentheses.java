import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        // Quick check: if the length is odd, it cannot be valid
        if (s.length() % 2 != 0) {
            return false;
        }

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            // Push expected closing brackets onto the stack when seeing an opening bracket
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                // If stack is empty or character doesn't match top of stack, invalid
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }

        // If stack is empty, all opening brackets were properly closed
        return stack.isEmpty();
    }
}