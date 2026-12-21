class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            map.put(score[i], i);
        }
        mergeSort(score, 0, n-1);
        String[] sol = new String[n];
        for(int i=0; i<n; i++) {
            int key = score[i];
            int ind = map.get(key);
            if(i == 0){
                sol[ind] = "Gold Medal";
            } else if(i == 1){
                sol[ind] = "Silver Medal";
            } else if(i == 2){
                sol[ind] = "Bronze Medal";
            } else {
                sol[ind] = i + 1 + "";
            }
        }
        return sol;
    }

    private void mergeSort(int[] arr, int start, int end) {
        if(start >= end) return;
        int mid = start + (end - start)/2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid+1, end);
        combine(arr, start, mid, end);
    }

    private void combine(int arr[], int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int i = start, j = mid+1;
        int ind = 0;
        while(i <= mid && j <= end) {
            if(arr[i] > arr[j]) {
                temp[ind] = arr[i++]; 
            } else {
                temp[ind] = arr[j++];
            }
            ind++;
        }
        while(i <= mid) {
            temp[ind++] = arr[i++];
        }
        while(j <= end) {
            temp[ind++] = arr[j++];
        }
        ind = 0;
        while(start <= end) {
            arr[start++] = temp[ind++];
        }
    }
}