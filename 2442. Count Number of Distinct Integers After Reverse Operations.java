class Solution {
    public int countDistinctIntegers(int[] nums) {
        // int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
            int n = num;
            int sum = 0;
            while(n > 0) {
                sum = sum * 10 + n % 10;
                n = n / 10;
            }
            set.add(sum);
        }
        return set.size();
    }
}