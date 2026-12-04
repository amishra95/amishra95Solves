class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {

    List<Integer> list = new ArrayList<>();   
    int n = nums.length;
    Arrays.sort(nums);
    int val = n/3;
    int count = 0;

for(int i = 0; i < n; i++){
    if(i > 0 && nums[i] == nums[i-1]){
        count++;
    }
    else{
        count = 1;
    }

    if(count == val +1){
        list.add(nums[i]);
    }
}



    return list;

        
    }
}
