import java.util.Arrays;
public class Array5Swap 
{
  
  public static void main (String []args )
  {
   
    int[]arr = {1,2,3,4,5,};
    swap(arr,0,4);
    System.out.println(Arrays.toString(arr)); // using Array module;


    for(int num : arr)  // Printing using enhanced for loop 
    {
      System.out.print(num+ " ");
    }
  
  }

   public static void swap(int [] arr, int index1 , int index2 )
    {
     
        int temp = arr[index1];
        arr[index1]= arr[index2];
        arr[index2]= temp;  

    }  

}