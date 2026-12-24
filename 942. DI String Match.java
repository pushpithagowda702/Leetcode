class Solution {
    public int[] diStringMatch(String s) {
        int n = s.length();
        int max = n, min = 0;
        int[] sol = new int[n+1];
        for(int i=0; i<n; i++) {
            char c = s.charAt(i);
            sol[i] = (c == 'I') ? min++ : max--;
        }
        sol[n] = max;
        return sol;
    }
}