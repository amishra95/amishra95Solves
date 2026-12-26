class Solution {
    public int kthLargestElement(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int n : nums){
            pq.offer(n);
        }

        while(!pq.isEmpty() && k > 1){
            pq.poll();
            k--;
        }

    return pq.peek();
       
    }
}
