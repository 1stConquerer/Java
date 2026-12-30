class Solution 
{
 public int singleNumber(int[] nums) 
   { int result = 0;
     for(int i : nums)
           result ^= i ;
     return result ;   
   }
}

class LC136Final
{

    public static void main(String a[])
    {
        int[] p = new int []{2,2,1};
        Solution s1 = new Solution();
       int rvalue =  s1.singleNumber(p);
       System.out.println(rvalue);
    }
}