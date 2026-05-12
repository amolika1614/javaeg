import java.sql.*;
class eg18psp
{
  public static void main(String gg[])
{
try
{  
    String city=gg[0];
 int statecode=Integer.parseInt(gg[1]);
  Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection;
connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug?useSSL=false","live_5_aug","live_5_aug");
Statement statement;
statement=connection.createStatement();
String sqlStatement="insert into city(name,state_code) values(' "+city+" ',"+statecode+")" ;
System.out.println(sqlStatement);
statement.executeUpdate(sqlStatement);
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