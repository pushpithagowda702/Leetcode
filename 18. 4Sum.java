class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> sol = new ArrayList<>();
        int i = 0;
        while(n - i >= 4) {
            int j = i + 1;
            while(n - j >= 3) {
                int left = j + 1, right = n - 1;
                while(left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if(sum == (long) target) {
                        sol.add(new ArrayList<>(List.of(nums[i], nums[j], nums[left], nums[right])));
                        left++;
                        right--;
                        while(left < right && nums[left] == nums[left - 1]) {
                            left++;
                        }
                        while(left < right && nums[right] == nums[right + 1]) {
                            right--;
                        }
                    } else if(sum > (long) target) {
                        right--;
                    } else {
                        left++;
                    }
                }
                j++;
                while(j < n && nums[j] == nums[j-1]) {
                    j++;
                }
            }
            i++;
            while(i < n && nums[i] == nums[i-1]) {
                    i++;
            }
        }
        return sol;
    }
}