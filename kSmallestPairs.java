// TLE error showing up, improving the solution
class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        res = new ArrayList<>(); 
        backtrack(new ArrayList<>(), nums1, nums2);
            res.sort((a, b) -> Long.compare((long) a.get(0) + a.get(1),
                                    (long) b.get(0) + b.get(1)));
    return new ArrayList<>(res.subList(0, Math.min(k, res.size())));
    }
    
    public void backtrack(List<Integer> list, int[] nums1, int[] nums2){
        if(list.size() == 2){
            res.add(new ArrayList<>(list));
            return;
        }
    int[] array;
     
     if (list.size() == 0) {
            array = nums1;
        } else {
            array = nums2;
        }
    
    for(int num : array){
        list.add(num);
        backtrack(list, nums1, nums2);
        list.remove(list.size()-1);
    }
    
    }
}
