class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int m = operations.length;
        for(int i=0; i<n; i++) {
            map.put(nums[i], i);
        }

        for(int i=0; i<m; i++) {
            int ind = map.get(operations[i][0]);
            map.remove(operations[i][0]);
            map.put(operations[i][1], ind);
            nums[ind] = operations[i][1];
        }
        return nums;
    }
}