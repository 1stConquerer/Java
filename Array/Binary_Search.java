// needs a sorted array 
class Binary_Search 
{
    public static void main(String []a)
    {
       int[] nums = {-12,-2,0,1,2,14,15,19,37};
       int target= 0 ;
       int index = BinarySearch(nums,target);
       if(index != -1 )
       {
        System.out.println("Element found at index : "+index);
       }
       else 
       {
        System.out.println("Element not found ");
       }


    }

    public static int BinarySearch(int[]nums, int target )
    {
        int start = 0 ;
        int end = nums.length-1;
        while(start<=end )
        {
             int mid = start + (end-start) / 2 ;
             if (nums[mid] == target)
             {
                return mid ;
             }
             else if(target > nums[mid])
             {
                start = mid+1;
             }
             else 
             end = mid -1; 
        }
        return -1;
    
    }
}