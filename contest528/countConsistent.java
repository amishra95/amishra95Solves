// This includes a case condition of having O(n)^2. 
class Solution {
    public int countConsistent(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int[] sub = Arrays.copyOfRange(nums, i, j + 1);
                if (andOfArray(sub) == minValue(sub)) {
                    count++;
                }
            }
        }
        return count;
    }

    public int minValue(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }

    public int andOfArray(int[] nums) {
        int result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result &= nums[i];
        }
        return result;
    }
}
