import java.sql.*;
class CreateInsertRecord
{
public static void main(String args[])
{
try
{
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Jagandemo","root","Jagan@123");
Statement ps=con.createStatement();
ps.execute("create table MCAStudent(sid int, sname varchar(20), phnum int)");
Statement st=con.createStatement();
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(1,'jagan',810696)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(2,'Sagar',730664)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(3,'rahul',81044)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(4,'bharath',810655)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(5,'vinay',990099)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(6,'prakash',889988)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(7,'sairam',999777)");
st.executeUpdate("insert into MCAStudent(sid,sname,phnum)values(8,'mohann',987654)");
System.out.println("student table inserted succesfully");
}
catch(Exception e)
{
System.out.println("student table not inserted exception is there......");
}
}
}
