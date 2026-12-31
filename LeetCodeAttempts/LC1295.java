//1295. Find Numbers with Even Number of Digits
class LC1295
{
 public static void main(String[] args )

 {
   int[] nums = new int[]{12, 345, 2, 6, 7896};
   System.out.println(findNumbers(nums));
 }

 public static int findNumbers(int[] nums) 
 {
     int count = 0;
      for(int i : nums)
      {
        if(even(i)%2==0)
        count++;
      }
      return count;

 }

 public static int even(int i)
 {

    if (i<0)
    i = i*-1;
    
    return (int)((Math.log10(i))+1);
 }

}
