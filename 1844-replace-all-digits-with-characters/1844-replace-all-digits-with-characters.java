class Solution {
    public String replaceDigits(String s) {
     // char array
     //string
     int n = s.length();
     char ch[] = s.toCharArray();
     for(int i = 0; i < n-1; i+=2)
       {
           int num = ch[i+1] -'0';
          ch[i+1] = (char)(ch[i] + num);
        
       }
    return String.valueOf(ch);
       }
}