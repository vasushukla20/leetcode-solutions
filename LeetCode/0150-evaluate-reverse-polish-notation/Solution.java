class Solution {
    public int evalRPN(String[] tokens) {
        int top=-1;
        int[] stack = new int[tokens.length];
        for (int i=0;i<tokens.length;i++){
        if (tokens[i].equals("*")) {
                stack[top-1] = stack[top-1] * stack[top];
                top--;
            }
            else if (tokens[i].equals("+")) {
                stack[top-1] = stack[top-1] + stack[top];
                top--;
            }
            else if (tokens[i].equals("/")) {
                stack[top-1] = stack[top-1] / stack[top];
                top--;
            }
            else if (tokens[i].equals("-")) {
                stack[top-1] = stack[top-1] - stack[top];
                top--;
            }
            else {
                stack[++top] = Integer.parseInt(tokens[i]);
            }
        }

        return stack[top];
    }
}