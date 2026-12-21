class Solution {
    public int calPoints(String[] operations) {
        int n = operations.length;
        Stack<Integer> stack = new Stack<>();
        int sol = 0;
        for(int i=0; i<n; i++) {
            String s = operations[i];
            switch(s) {
                case "C":
                    stack.pop();
                    break;
                case "D":
                    stack.push(stack.peek()*2);
                    break;
                case "+":
                    Integer prev = stack.pop();
                    Integer sum = prev + stack.peek();
                    stack.push(prev);
                    stack.push(sum);
                    break;
                default:
                    stack.push(Integer.valueOf(s));
                    break;
            }
        }

        while(!stack.isEmpty()) {
            sol += stack.pop();
        }
        return sol;
    }
}