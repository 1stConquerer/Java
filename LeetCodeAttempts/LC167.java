//Two Sum II - Input Array Is Sorted
// prints the position of the elements not the index,
// So basically starts from 1 
import java.util.Arrays;
class LC1672
{
    public static void main (String[] args )
    {
       int[] nums ={2,7,11,15};
       System.out.println(Arrays.toString(twoSum(nums,9)));
    }
     public static int[] twoSum(int[] nums, int target) {
        int i= 0;
        int j= nums.length -1;
     while(i<j)
     { int sum = 0;
       sum = nums[i]+nums[j];
       if (sum == target)
       {
        int[] a = {i+1,j+1};
        return a;
       }
       else if (sum < target)
       i++;
       else 
       j--;

     }
     int[] b ={0};
     return b ;
        
    }
}