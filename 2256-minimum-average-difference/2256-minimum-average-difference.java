class Solution {
    public int minimumAverageDifference(int[] nums) {
       
       long sum = 0;
       long min = Long.MAX_VALUE;
       int index = 0;
       int n = nums.length;
       for(int i = 0; i < n; i++)
       {
        sum+=nums[i];
       }
       long left = 0;
       for(int i = 0; i < n; i++)
       {
        left+=nums[i];
        long right  = sum - left;
        long avg1 = left/(i+1);
        long avg2 = (n-1  == i) ? 0 : right/(n-1-i);
        long diff = Math.abs(avg1 - avg2);
        if(diff < min)
        {
            min = diff;
            index = i;
        }

       }
       return index;
    }
}