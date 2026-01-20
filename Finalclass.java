final class Parent
{
 final void student()
{
 System.out.println("this is parent");
}
}
class Child extends Parent
{
}
class Finalclass
{
 public static void main(String args[])
{
  Child obj=new Child();
  obj.student();
}
}