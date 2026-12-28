class Student
{
int roll ;
String name;
}

class Array4Objects
{
    public static void main(String a[])
    {
      Student s1 = new Student();
      Student s2 = new Student();
      Student s3 = new Student();

      s1.roll=12;
      s1.name = "Sai";
      s2.roll=11;
      s2.name = "Suyash";
      s3.roll=9;
      s3.name = "Sumit";
      // creating Array of Objects , wish me luck mfs !
      Student arr[] = new Student[3];
      arr[0] = s1;
      arr[1]= s2;
      arr[2]=s3;
      for(int i=0;i<arr.length;i++)
      {
        System.out.println(arr[i].name+" : "+arr[i].roll);
      }
      
      // Printing using Enhanced for loop 
      System.out.println("\nPrinting using enhanced for loop -> \n");

      for (Student i : arr)
      {
        System.out.println(i.name+" : "+i.roll);
      }
    }
}