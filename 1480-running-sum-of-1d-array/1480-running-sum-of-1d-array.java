class Solution {
    public int[] runningSum(int[] nums) {
        int previous_sum=0;
        for(int i=0;i<nums.length;i++){
            nums[i]=previous_sum+=nums[i];
        }
        return nums;
    }
}