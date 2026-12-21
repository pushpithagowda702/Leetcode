class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> sStk = new Stack<>();
        Stack<Character> tStk = new Stack<>();
        stackFill(s, sStk);
        stackFill(t, tStk);
        while(!sStk.isEmpty() && !tStk.isEmpty()) {
            if(sStk.peek() != tStk.peek()) return false;
            sStk.pop();
            tStk.pop();
        }
        return sStk.size() == tStk.size();
    }

    private void stackFill(String s, Stack<Character> stk) {
        int len = s.length();
        for(int i=0; i<len; i++) {
            char c = s.charAt(i);
            if(c == '#') {
                if(!stk.isEmpty()) stk.pop();
            } else {
                stk.push(c);
            }
        }
    }
}