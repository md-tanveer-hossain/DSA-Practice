class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        int[] copy = new int[n];
        System.arraycopy(nums, n - k, copy, 0, k);     
        System.arraycopy(nums, 0, copy, k, n - k);     
        System.arraycopy(copy, 0, nums, 0, n);        
    }
}