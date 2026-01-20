import java.sql.Connection;
import java.sql.DriverManager;
class CreateRecord
{
public static void main(String args[])
{
try
{
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Jagandemo","root","Jagan@123");
Statement st=con.createStatement();
st.execute.Update("create table MCAStudent(sid int ,sname varchar(20),phnum int)");
System.out.println("student table created succesfully");
}
catch(Exception e)
{
System.out.println("student table not created exception is there......");
}
}
}
