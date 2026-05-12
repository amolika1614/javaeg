import java.sql.*;
class eg18psp
{
  public static void main(String gg[])
{
  try
{
   Class.forName("com.mysql.cj.jdbc.Driver");
  Connection c;
c=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug?useSSL=false","live_5_aug","live_5_aug");
Statement s;
s=c.createStatement();
s.executeUpdate("insert into city(name,state_code) values('Bhopal',1)");
s.close();
c.close();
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