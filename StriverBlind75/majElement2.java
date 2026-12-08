// Faster Solution O(N) and O(N) 
class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
       
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int val = nums.length/3;


        
    for(int num : nums){
        int count = map.getOrDefault(num, 0)+1;
        map.put(num, count);
    
     if(count == val+1){
        list.add(num);
     }
     }
        return list;
    }

}

// Worst Solution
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
