class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>  h = new HashMap<>();
      for(int i = 0; i < nums.length; i++)
      {
           h.put(nums[i] , i);
      }
      for(int i = 0; i < operations.length; i++ )
      {
        int old = operations[i][0];
        int newval= operations[i][1];
        int id = h.get(old);
        nums[id] = newval;
        h.remove(old);
        h.put(newval,id);
      }
   return nums;
    }
}     