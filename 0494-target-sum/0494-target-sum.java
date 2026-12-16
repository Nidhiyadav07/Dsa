class Solution {
    public int tar(int[] nums,int target,int sum,int i){
        if (i == nums.length) {
            return sum == target ? 1 : 0;
        }

        int pos = tar(nums, target, sum + nums[i], i + 1);
        int neg = tar(nums, target, sum - nums[i], i + 1);

        return pos + neg;
    }
    public int findTargetSumWays(int[] nums, int target) {
       return tar(nums,target,0,0);
    }
}