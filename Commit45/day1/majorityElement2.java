class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        
        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        for( int num: nums){
            map.put(num, map.getOrDefault(num,0)+1);
            if(map.get(num) == n/3 + 1){ // imp to compare with boolean case where we add only 1 as a count
                list.add(num);
            }
        }

        return list;
   
        
    }
}
