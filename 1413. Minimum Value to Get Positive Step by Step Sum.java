class Solution {
    public int minStartValue(int[] nums) {
        int n = nums.length;
        int prefixSum = 1;
        int count = 1;
        for(int i=0; i<n; i++) {
            prefixSum += nums[i];
            if(!(prefixSum > 0)) {
                count += Math.abs(prefixSum) + 1;
                prefixSum = 1;
            }
        }
        return count;
    }
}