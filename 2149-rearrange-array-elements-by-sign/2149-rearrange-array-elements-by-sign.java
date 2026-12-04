class Solution {
    public int[] rearrangeArray(int[] nums) {
        int p_idx = 0;
        int n_idx = 1;
        int[] arr = new int[nums.length];
        for(int i=0; i<nums.length; i++) {
            if(nums[i] < 0) {
                arr[n_idx] = nums[i];
                n_idx +=2;
            } else {
                arr[p_idx] = nums[i];
                p_idx +=2;
            }
        }
        return arr;
    }
}