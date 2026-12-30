import java.util.Arrays;
import java.util.Scanner;
public class Array6Reverse extends Array5Swap
{

 public static void main (String[] args)
 {
  Scanner sc = new Scanner(System.in);
  int[] arr = new int[5];
    
  
  System.out.print("Enter " +arr.length+ " elements in array:  ");

  
  for(int i=0;i<arr.length;i++)
  {
    arr[i]=sc.nextInt();
  }
  reverse(arr);
  System.out.println(Arrays.toString(arr));
     
 }
 public static void reverse(int[]arr)
 {
    int i=0 ;
    int j=arr.length-1;
   while(i<j)
   {    
       swap(arr,i,j);
        i++;
        j--;
   }

 }


}