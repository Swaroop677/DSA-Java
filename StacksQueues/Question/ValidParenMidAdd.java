package StacksQueues.Question;

import java.util.Stack;
// Leetcode 921: Minimum Add to Make Parentheses Valid
public class ValidParenMidAdd {
    public int minAddToMakeValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (ch == ')') {
                    if (stack.isEmpty() && stack.peek() == '(') {
                        stack.pop();
                    }
                }
                if (ch == '}') {
                    if (stack.isEmpty() && stack.peek() == '{') {
                        stack.pop();
                    }
                }
                if (ch == ']') {
                    if (stack.isEmpty() && stack.peek() == '[') {
                        stack.pop();
                    }
                }
            }
        }
        return stack.size();
    }
}
