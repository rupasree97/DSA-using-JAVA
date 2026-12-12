class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max1 = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;
        long prod = 0;
        for(int i  = 0; i < n; i++)
        {
           if(Math.abs(nums[i]) > max1)
           {
            max2 = max1;
            max1 = Math.abs(nums[i]);
           }
           else if(Math.abs(nums[i]) > max2)
            {
               max2 = Math.abs(nums[i]);
           }
          
        }
       
        prod = (max1)* (max2)*100000;
    
    return prod;
    }
}