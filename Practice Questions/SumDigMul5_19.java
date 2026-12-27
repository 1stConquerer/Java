// The numbers between 1 to 100 who's sum of digits is mulitlple of 5

class SumDigMul5_19 
{
 
 public static void main(String a[])
  { 
    System.out.println("The numbers between 1 to 100 who's sum of digits is mulitlple of 5 - ");
    for(int i=1;i<100;i++)
    { 
       int number = i;
        int sum = 0;
        while(number>0)
        {
            sum+=number%10;
            number = number/10;
        }
        if(sum%5==0)
        {
            System.out.print(i+" ");
        }
    }
  } 

}