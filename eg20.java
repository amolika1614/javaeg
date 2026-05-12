import java.sql.*;
class eg20psp
{
 public static void main (String gg[])
{
try
{
     String name=gg[0];
  int stateCode=Integer.parseInt(gg[1]);
Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection;
connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug?useSSL=false&allowPublicKeyRetrieval=true","live_5_aug","live_5_aug");
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("insert into city(name,state_code) values( ? , ?)");
preparedStatement.setString(1,name);
preparedStatement.setInt(2,stateCode);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
System.out.println("City inserted");

}catch(ClassNotFoundException cnfe)
{
System.out.println(cnfe);
}
catch(SQLException sqlException )
{
System.out.println(sqlException);
}
}
}