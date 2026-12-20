class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            int largest=nums[i];
            int smallest=nums[i];
            for(int j=i; j<nums.length; j++){
                largest = Math.max(nums[j],largest);
                smallest = Math.min(nums[j],smallest);
                sum+=largest-smallest;
            }
        }
        return sum;
    }
}