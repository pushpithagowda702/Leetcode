class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        if(n <= 1) return 0;
        Arrays.sort(nums);
        int i = 0, j = 1;
        int ans = 0;
        while(j < n && i < n) {
            while(j < n && nums[i] == nums[j]) j++;
            if(j < n && nums[j] - nums[i] == 1) {
                while(j < n && nums[j] - nums[i] == 1) {
                    j++;
                }
                ans = Math.max(ans, j-i);
            } else if(j < n){
                i++;
                while(i < n && nums[i] == nums[i - 1]) i++;
            }
        }
        return ans;
    }
}