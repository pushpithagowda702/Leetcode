class Solution {
    public int arrangeCoins(int n) {
        int start = 1, end = n;
        while(start <= end) {
            int mid = start + (end - start)/2;
            int coin = mid*(mid+1)/2;
            if(coin == n) {
                return mid;
            } else if(coin > n) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return end;
    }
}