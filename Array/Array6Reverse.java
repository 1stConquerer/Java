import java.util.Arrays;
public class Array6Reverse extends Array5Swap
{

 public static void main (String[] args)
 {
  int[] arr = {5,4,3,2,1} ; 
  reverse(arr);
  System.out.println(Arrays.toString(arr));
     
 }
 public static void reverse(int[]arr)
 {
    int i=0 ;
    int j=arr.length-1;
   while(i<j)
   {     i++;
        j--;
       swap(arr,i,j);
       
   }

 }


}