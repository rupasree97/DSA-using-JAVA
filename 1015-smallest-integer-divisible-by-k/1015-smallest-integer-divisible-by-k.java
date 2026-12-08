class Solution {
    public int smallestRepunitDivByK(int k) {
        int n  = 0;
        if( k == 1)
        return 1;
      
        for(int i = 0; i < k; i++)
        {
          
             n = (n * 10 + 1)%k;
             if(n == 0)
            return i+1;
        
    
        }
        return -1;

    }
}