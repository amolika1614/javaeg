import java.sql.*;
class eg70psp
{
public static void main(String gg[])
{
  try
{
Class.forName("com.mysql.cj.jdbc.Driver");
Connection c;
c=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug ?useSSL=false","live_5_aug","live_5_aug"
);
Statement s;
s=c.createStatement();
ResultSet r;
String eid ,ename,dob,city,state;
int salary;
char gender;
r=s.executeQuery("select  employee.emp_id,employee.name,employee.date_of_birth,employee.gender,employee.salary,city.name as \"city\" ,state.name as \"state\" from employee inner join city on employee.city_code=city.code inner join state on  city.state_code=state.code");
while(r.next())
{
   eid=r.getString("emp_id");
 ename=r.getString("name").trim();
dob=r.getString("date_of_birth");
gender=r.getString("gender").charAt(0);
salary=r.getInt("salary");
city=r.getString("city").trim();
state=r.getString("state").trim();
  System.out.println(eid+","+ename+","+dob+","+gender+","+salary+","+city+","+state);
}
r.close();
s.close();
c.close();
}catch(ClassNotFoundException cnfe)
{
 System.out.println(cnfe);
}catch(SQLException sqlException)
{
   System.out.println(sqlException);
}
}
}