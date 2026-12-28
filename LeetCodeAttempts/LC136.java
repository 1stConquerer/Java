class Solution {
    public int singleNumber(int[] nums) 
   { 
        for(int i=0;i<nums.length;i++)
        { 
          boolean bool =  false;
          for (int j=0;j<nums.length;j++)
          {
              if(i==j)
             {
                 continue;
               
             }
            if(nums[i]==nums[j])
            {
                bool = true ;
               
            }
           }
            if (bool == false)
            {
              return nums[i];
            }
        }
    return 0 ;    
   }
}

class LC136
{

    public static void main(String a[])
    {
        int[] p = new int []{2,2,1};
        Solution s1 = new Solution();
       int rvalue =  s1.singleNumber(p);
       System.out.println(rvalue);
    }
}