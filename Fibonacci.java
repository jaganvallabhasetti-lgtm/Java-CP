// 1.Write a Java Program to generate Fibonacci sequence for n numbers 

import java.util.Scanner;

class Fibonacci
{
public static void main(String args[])
{
int a,b,c,n;
a=0;
b=1;
Scanner sc=new Scanner(System.in);
System.out.println("enter n value");
n=sc.nextInt();
System.out.println("fibonacci series are:");
for(int i=1;i<=n;i++)
{
System.out.println(a);
c=a+b;
a=b;
b=c;
}
}
}