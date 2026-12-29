class Person
{
 private String name;
 private int age; 
 
 public Person() // Explicit No-argument constructor 
 {
    name = "Gay";
    age  = 21;
   System.out.print(name+": ");
   System.out.println(age);
   }
 
 
 public Person(String name,int age ) // Parameterized constructor 
 {
   this.name = name ;
   this.age = age ;
 }

public Person(Person chad)// Copy Constructor 
{
    this.name = chad.name;
    this.age = chad.age;
}
 
 public void getInfo()
 {
   System.out.print(name+": ");
   System.out.println(age);
 }
}

public class Constructor1
{
    public static void main(String a[])
    {
      new Person().getInfo(); // Anonymous object 
      Person p = new Person();
      Person p1 = new Person("Suyash",20);
      Person p2 = new Person("Parth",21);
      Person p3 = new Person(p1);
      p1.getInfo();
      p2.getInfo();
      p3.getInfo();
    }
}