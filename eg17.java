import java.sql.*;
class eg17psp
{
   public static void main(String gg[])
{
  try
{
   Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection;
connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug?useSSL=false","live_5_aug","live_5_aug");
Statement statement;
statement=connection.createStatement();
statement.executeUpdate("insert into city(name,state_code) values ('Agar',1)");
statement.close();
connection.close();

}catch(ClassNotFoundException cnfe)
{
 System.out.println(cnfe);
}
catch(SQLException sqlException)
{
System.out.println(sqlException);
}
}
}