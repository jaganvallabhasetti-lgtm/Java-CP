import java.sql.*;
class UpdateRecord
{
    public static void main(String... args)
    {
       try
       {
           Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Jagandemo","root","Jagan@123");
           Statement st=con.createStatement();
           st.executeUpdate("update MCAStudent set sname='rahuuuuu' where sid=3");
           System.out.println("data updated successfully");
      }

      catch(SQLException e)
      {
          System.out.println(e);
       }
  }
}