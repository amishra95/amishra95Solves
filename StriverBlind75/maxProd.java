class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = Integer.MIN_VALUE;
        int suffixProd = 1;
        int prefixProd = 1;
        
        
        for(int i = 0; i < nums.length; i++){
           if(suffixProd == 0)
            suffixProd = 1;
           
           if(prefixProd == 0)
            prefixProd = 1;
           
           prefixProd *= nums[i];
           suffixProd *= nums[nums.length-i-1];
         
         maxProd = Math.max(maxProd, Math.max(prefixProd, suffixProd));
         }

    
    return maxProd;

    }
}
