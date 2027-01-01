class Solution {
    public int maxSubArray(int[] nums) {
        int[] arr = new int[nums.length+1];
        arr[0] = nums[0];
        int max = arr[0];

    for(int i = 1; i < nums.length; i++){
        arr[i] = Math.max(nums[i], arr[i-1]+nums[i]);
        max = Math.max(arr[i], max);

    }
    
    return max;

    }
        


    
}
