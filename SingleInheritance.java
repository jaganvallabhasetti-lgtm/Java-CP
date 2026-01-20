// 5.write a java program to implement single inheritance
class Sub
{
  public void subMsg(){
    System.out.println("This is Base class");
}
}
class Super extends Sub
{
 public void superMsg()
{
  System.out.println("this is parent class");
}
}

class SingleInheritance
{
public static void main(String[]args)
{
  System.out.println("single inherited");
 Super obj=new Super();
 obj.superMsg();
 obj.subMsg();

}
}