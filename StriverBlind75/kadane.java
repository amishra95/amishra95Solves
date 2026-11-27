class Solution {
    public int maxSubArray(int[] nums) {
        int[] array = new int[nums.length];
    
        array[0] = nums[0];
        int maxSum = array[0];

    for(int i = 0; i < array.length-1; i++){
        array[i+1] = Math.max(nums[i+1], nums[i+1]+ array[i]);
        maxSum = Math.max(maxSum, array[i+1]);
    }
    return maxSum;

    }
}
