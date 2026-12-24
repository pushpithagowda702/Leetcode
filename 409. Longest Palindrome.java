class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];
        int count = 0;

        for (char c : s.toCharArray()) {
            freq[c]++;

            if (freq[c] % 2 == 0) {
                count += 2;
            }
        }

        return count + (count < s.length() ? 1 : 0);
    }
}