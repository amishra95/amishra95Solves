class Solution {
    public int MaximumNonOverlappingIntervals(int[][] intervals) {
    
    int count = 0;
   
    Arrays.sort(intervals,(a,b) -> Integer.compare(a[1],b[1]));
   int b1 = intervals[0][1];


    for(int i = 1; i < intervals.length; i++){
    int a2 = intervals[i][0];
    int b2 = intervals[i][1];

        if(a2 < b1){
            count++;
        }
        else if(a2 >= b1){
            b1 = b2;
        }
        else
        continue;

    }
    return count;

    }
}
