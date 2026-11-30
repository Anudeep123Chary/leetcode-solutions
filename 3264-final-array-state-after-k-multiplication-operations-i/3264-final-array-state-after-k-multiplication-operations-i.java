class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        
        for(int i=0; i<k; i++) {
            int smallest = 0;
            for(int j=1; j<nums.length; j++) {
                if(nums[smallest] > nums[j]) {
                    smallest = j;
                }
            }
            nums[smallest] *= multiplier;
        }
        return nums;
    }
}