class Person
{
 private String name;
 private int age; 
 
public void setName(String name)
{
   this.name = name ;
}
 public void setAge(int age)
{
   this.age = age ;
}
public void getName()
{
   System.out.println(name);
}
public void getAge()
{
   System.out.println(age);
}
}

public class Encapsulation
{
    public static void main(String a[])
    {
      Person p1 = new Person();
      Person p2 = new Person();
      p1.setName("s");
      p1.setAge(20);
      p2.setName("k");
      p2.setAge(12);

      p1.getName();
      p1.getAge();
      p2.getName();
      p2.getAge();
    }
}