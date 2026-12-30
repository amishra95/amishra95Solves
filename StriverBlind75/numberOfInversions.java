class Solution {
    public long numberOfInversions(int[] nums) {
        return mergeSort(nums, new int[nums.length], 0, nums.length - 1);
    }

    private long mergeSort(int[] nums, int[] temp, int left, int right) {
        if (left >= right) return 0;

        int mid = left + (right - left) / 2;
        long count = mergeSort(nums, temp, left, mid)
                   + mergeSort(nums, temp, mid + 1, right);
        return count + merge(nums, temp, left, mid, right);
    }

    private long merge(int[] nums, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        long count = 0;

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                count += mid - i + 1;   // nums[i..mid] are all > nums[j]
                temp[k++] = nums[j++];
            }
        }
        while (i <= mid) temp[k++] = nums[i++];
        while (j <= right) temp[k++] = nums[j++];

        for (int p = left; p <= right; p++) nums[p] = temp[p];
        return count;
    }
}
