class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0;
        int sum = nums[i] + nums[1] + nums[2];
        while(i < n) {
            int j = i + 1;
            int k = n - 1;
            while(j < k) {
                int total = nums[i] + nums[j] + nums[k];
                if(Math.abs(total - target) < Math.abs(sum - target)) {
                    sum = total;
                }

                if(total < target) {
                    j++;
                } else if(total > target) {
                    k--;
                } else {
                    return sum;
                }

            }
            i++;
        }
        return sum;
    }
}