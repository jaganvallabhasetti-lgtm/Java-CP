
import mypack.Addition;
class TestClassPackage
{
 public static void main(String args[])
 {
 Addition o1=new Addition();
 int r= o1. sum(15,25);
 int res=o1.sum(45,33);
 System.out.println("Sum="+r);
 System.out.println("Sum2="+res);
 }
}