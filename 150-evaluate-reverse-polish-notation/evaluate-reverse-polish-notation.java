class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i = 0;i<tokens.length; i++)
        {
            String ch = tokens[i];
            if (!ch.equals("+") && !ch.equals("-") &&
                !ch.equals("*") && !ch.equals("/")) {

                stack.push(Integer.parseInt(ch));
            }
            else{
                int b = stack.peek();
                stack.pop();
                int a = stack.peek();
                stack.pop();
                int result = 0;
                switch (ch)
                {
                    case "+":
                        result = a+b;
                        break;
                    case "-":
                        result = a-b;
                        break;
                    case "*":
                        result = a*b;
                        break;
                    case "/":
                        result = a/b;
                        break;
                        
                }
                stack.push(result);
            }
        }
        return stack.peek();
    }
}