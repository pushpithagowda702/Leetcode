class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0, j = 0;
        int m = nums1.length, n = nums2.length;
        List<Integer> sol = new ArrayList<>(); 
        while(i < m && j < n) {
            if(nums1[i] == nums2[j]) {
                sol.add(nums1[i]);
                i++;
                j++;
            } else if(nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return sol.stream().mapToInt(Integer::intValue).toArray();
    }
}