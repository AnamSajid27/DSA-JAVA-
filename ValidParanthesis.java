package LinkedList;

import java.util.Stack;

public class ValidParanthesis {
    public static void main(String[] args) {
        String s = "{[()]}";
        isValid(s);

    }

    private static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (isBracketOpen(c)) {
                stack.push(c);
            } else {
                if (stack.size() ==0){
                    return false;
                } else {
                    if(areBracketsMatching(stack.peek(),c)){
                        stack.pop();
                    } else return false;
                }
            }
        }
        return stack.size()==0;
    }
    private static boolean areBracketsMatching ( char c, char d){
        if (c == '(' && d == ')') {
            return true;
        } else if (c == '{' && d == '}') {
            return true;
        } else if (c == '[' && d == ']') {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isBracketOpen(char c){
        switch (c) {
            case '(':
            case '{':
            case '[':
                return true;
            default:
                return false;
        }
    }
}
