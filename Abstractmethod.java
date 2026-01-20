abstract class Parent
{
 abstract void teacher();
 void student()
{
 System.out.println("This is Student");
}
}
class Child extends Parent
{
void teacher()
{
 System.out.println("This is teacher");

}
}
class Abstractmethod
{
 public static void main(String args[])
{
  Child obj=new Child();
  obj.teacher();
  obj.student();
}
}