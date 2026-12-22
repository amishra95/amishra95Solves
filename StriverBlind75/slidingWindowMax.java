// Correct solution using Priority Queue(Heaps)
class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        int n = arr.length;
        int[] b = new int[n - k + 1];

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(arr[y], arr[x])
        );

        for (int i = 0; i < n; i++) {
            pq.add(i);  // fixed

            while (pq.peek() <= i - k) {
                pq.poll();
            }

            if (i >= k - 1) {
                b[i - k + 1] = arr[pq.peek()];
            }
        }
        return b;
    }
}
// TLE 
class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int index = 0;
        int[] b = new int[n - k + 1];            

        for (int right = k - 1; right < n; right++) {  
            int max = arr[left];
            for (int i = left; i <= right; i++) {      
                if (arr[i] > max) {
                    max = arr[i];
                }
            }
            b[index] = max;
            index++;
            left++;
        }
        return b;
    }
}
