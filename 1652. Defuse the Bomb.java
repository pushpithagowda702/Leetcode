class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] ans = new int[n];
        int sum = 0;
        if(k == 0) {
            Arrays.fill(ans, 0);
        } else if(k > 0) {
            for(int i=1; i<=k; i++) {
                sum += code[i];
            }
            for(int i=0; i<n; i++) {
                ans[i] = sum;
                sum = sum - code[(i+1)%n] + code[(i+k+1)%n];
            }
        } else {
            k = -k;
            for(int i=n-k; i<n; i++) {
                sum += code[i];
            }
            for(int i=0; i<n; i++) {
                ans[i] = sum;
                sum = sum - code[(i-k+n)%n] + code[i];
            }
        }
        return ans;
    }
}