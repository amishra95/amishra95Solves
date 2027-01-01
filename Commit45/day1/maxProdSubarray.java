class Solution {
    public int maxProduct(int[] nums) {
    
    int prodVal = nums[0];
    int maxVal = nums[0];
    int endProdVal = nums[nums.length-1];
    int endVal = nums[nums.length-1];
    
    
    for(int i = 1; i < nums.length; i++){
        if(prodVal == 0){
            prodVal = 1;
        }
        prodVal *= nums[i];
        if(prodVal > maxVal){
            maxVal = prodVal;
        }
        
    }
 
 for(int i = nums.length-2; i >=0; i--){
   if(endProdVal == 0){
    endProdVal = 1;
   }
    endProdVal *= nums[i];
    if(endProdVal > endVal){
        endVal = endProdVal;
    }
 }

    return Math.max(endVal, maxVal);
    }
}
