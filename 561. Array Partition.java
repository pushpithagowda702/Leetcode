class Solution {
    public int arrayPairSum(int[] nums) {
        int n = nums.length;
        mergeSort(nums, 0, n-1);
        int sum = 0;
        for(int i=0; i<n; i+=2) {
            sum += nums[i];
        }
        return sum;
    }
    private void mergeSort(int[] arr, int start, int end) {
        if(start >= end) return;
        int mid = start + (end - start)/2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid+1, end);
        merge(arr, start, mid, end);
    }
    private void merge(int[] arr, int start,int mid, int end) {
        int[] temp = new int[end - start + 1];
        int i=start, j=mid+1, k=0;
        while(i <= mid && j <= end) {
            if(arr[i] < arr[j]) {
                temp[k] = arr[i++];
            } else {
                temp[k] = arr[j++];
            }
            k++;
        }
        while(i <= mid) {
            temp[k++] = arr[i++];
        }
        while(j <= end) {
            temp[k++] = arr[j++];
        }
        k=0;
        while(start <= end) {
            arr[start++] = temp[k++];
        }
    }
}