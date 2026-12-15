class Solution {
    public long minimalKSum(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int prev = 0;
        long sum = 0;
        int count = k;
        for(int num : nums) {
            int take = 0;
            if(num > prev + 1) {
                take = num - prev - 1;
                take = Math.min(take, count);
                sum += (long) take * (2L * prev + 1 + take) / 2;
                count -= take;
            }
            prev = num;
            if(count == 0) return sum;
        }
        sum += (long) count * (2L * prev + 1 + count) / 2;
        return sum;
    }
}