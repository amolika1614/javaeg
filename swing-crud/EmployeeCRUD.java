import java.sql.*;
import java.util.*;
import javax.swing.table.*;
import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.text.*;
import java.awt.event.*;

class City {
    private int code;
    private String name;

    public City() {
        this.code = 0;
        this.name = "";
    }

    public City(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return this.code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name; // useful for JComboBox display
    }
}



/*class CityModel
{
public java.util.List<City> getCities()
{
//you write implementation

return null;
}
}*/




class Employee
{
private String empId;
private String name;
private java.sql.Date dateOfBirth;
private String cityName;
private char gender;
private int salary;

public Employee()
{
this.empId=" ";
this.name=" ";
this.dateOfBirth=null;
this.cityName=" ";
this.gender=(char)0;
this.salary=0;
}

public void setEmpId(String empId)
{
 this.empId=empId;
}

public String getEmpId()
{
return this.empId;
}

public void setName(String name)
{
 this.name=name;
}

public String getName()
{
return this.name;
}

public void setGender(char gender)
{
this.gender=gender;
}

public char getGender()
{
return this.gender;
}

public void setDateOfBirth(java.sql.Date dateOfBirth)
{
this.dateOfBirth=dateOfBirth;
}

public java.sql.Date getDateOfBirth()
{
return this.dateOfBirth;
}

public void setCityName(String cityName)
{
this.cityName=cityName;
}

public String getCityName()
{
return this.cityName;
}

public void setSalary(int salary)
{
this.salary=salary;
}

public int getSalary()
{
return this.salary;
}
}

class ModelException extends Exception
{
public ModelException(String message)
{
super(message);
}
}

class EmployeeModel extends AbstractTableModel
{
private java.util.List<Employee> employees;
private String [] titles;
public EmployeeModel()
{
this.populateEmployees();
}

public void populateEmployees()
{
this.titles=new String[3];
titles[0]="S.No.";
titles[1]="Id.";
titles[2]="Name";
//jdbc code to fetch data from employee table and populate employees list
employees=new ArrayList<Employee>();
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection;
connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_5_aug?allowPublicKeyRetrieval=true&useSSL=false","live_5_aug","live_5_aug");
Statement statement;
statement=connection.createStatement(); 
ResultSet resultSet;
resultSet=statement.executeQuery("select employee.emp_id,employee.name,employee.date_of_birth,city.name as city_name,employee.gender,employee.salary from employee inner join city on employee.city_code=city.code order by employee.name");
Employee employee;
while(resultSet.next())
{
employee=new Employee();
employee.setEmpId(resultSet.getString("emp_id").trim());
employee.setName(resultSet.getString("name").trim());
employee.setDateOfBirth(resultSet.getDate("date_of_birth"));
employee.setCityName(resultSet.getString("city_name").trim());
employee.setGender(resultSet.getString("gender").charAt(0));
employee.setSalary(resultSet.getInt("salary"));
employees.add(employee);
}
resultSet.close();
statement.close();
connection.close();
}catch(Exception exception)
{
System.out.println(exception);
System.exit(0); //application ends
}
}

public Employee getEmployee(int index)
{
if(index<0 || index>=this.employees.size()) return null;
return this.employees.get(index);
}

public int getRowCount()
{
return this.employees.size();
}

public int getColumnCount()
{
return this.titles.length;
}

public String getColumnName(int columnIndex)
{
return this.titles[columnIndex];
}

public boolean isCellEditable(int rowIndex,int columnIndex)
{
return false;
}
public Object getValueAt(int rowIndex,int columnIndex)
{
if(columnIndex==0) return rowIndex+1;
else if(columnIndex==1) return employees.get(rowIndex).getEmpId();
else return employees.get(rowIndex).getName();
}

public Class getColumnClass(int columnIndex)
{
if(columnIndex==0) return Integer.class;
else if(columnIndex==1) return 	String.class;
else return String.class;
}

public void addEmployee(Employee employee) throws ModelException
{

}



}

class EmployeeDetailPanel extends JPanel
{
private Employee employee=null;
private JLabel idCaptionLabel;
private JLabel idLabel;
private JLabel nameCaptionLabel;
private JLabel  nameLabel;
private JLabel  genderCaptionLabel;
private JLabel  genderLabel;
private JLabel  dateOfBirthCaptionLabel;
private JLabel  dateOfBirthLabel;
private JLabel  cityCaptionLabel;
private JLabel  cityLabel;
private JLabel  salaryCaptionLabel;
private JLabel  salaryLabel;

public EmployeeDetailPanel()
{
idCaptionLabel=new JLabel(" Id.  : ");
idLabel=new JLabel(" ");
nameCaptionLabel=new JLabel("Name :");
nameLabel=new JLabel(" ");
genderCaptionLabel=new JLabel("Gender  : ");
genderLabel=new JLabel(" ");
dateOfBirthCaptionLabel=new JLabel(" Date of birth :");
dateOfBirthLabel=new JLabel(" ");
cityCaptionLabel=new JLabel(" City : ");
cityLabel=new JLabel(" ");
salaryCaptionLabel=new JLabel(" Salary :");
salaryLabel=new JLabel(" ");
setLayout(new GridLayout(6,2));
add (idCaptionLabel);
add(idLabel);
add (nameCaptionLabel);
add(nameLabel);
add (genderCaptionLabel);
add(genderLabel);
add (dateOfBirthCaptionLabel);
add(dateOfBirthLabel);
add (cityCaptionLabel);
add(cityLabel);
add (salaryCaptionLabel);
add(salaryLabel);
idCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
idLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));
nameCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
nameLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));
genderCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
genderLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));
dateOfBirthCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
dateOfBirthLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));
cityCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
cityLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));
salaryCaptionLabel.setFont(new Font("Times New Roman",Font.BOLD,18));
salaryLabel.setFont(new Font("Times New Roman",Font.PLAIN,18));

idCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
nameCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
genderCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
dateOfBirthCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
cityCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
salaryCaptionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
}

public void setEmployee(Employee employee)
{
idLabel.setText("");
nameLabel.setText("");
genderLabel.setText("");
dateOfBirthLabel.setText("");
cityLabel.setText("");
salaryLabel.setText("");

idLabel.setText(employee.getEmpId());
nameLabel.setText(employee.getName());

if(employee.getGender()=='M') genderLabel.setText("Male");
if(employee.getGender()=='F') genderLabel.setText("Female");

SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");
dateOfBirthLabel.setText(simpleDateFormat.format(employee.getDateOfBirth()));

cityLabel.setText(employee.getCityName());
salaryLabel.setText(String.valueOf(employee.getSalary()));


}


}



class EmployeeCRUDUI extends JFrame  implements  ListSelectionListener,ActionListener
{
private EmployeeModel employeeModel;
private JTable employeesTable;
private JScrollPane employeesTablePane;
private Container container;
private EmployeeDetailPanel employeeDetailPanel;
private ActionButtonPanel actionButtonPanel;
private SouthPanel southPanel;
private JButton addButton;
private JButton editButton;
private JButton deleteButton;
private AddPanel  addPanel;





class  ActionButtonPanel extends JPanel
{
ActionButtonPanel()
{
setLayout(new GridLayout(1,7));
add(new JLabel(" "));
add(addButton);
add(new JLabel(" "));
add(editButton);
add(new JLabel(" "));
add(deleteButton);
add(new JLabel(" "));
}
}

class SouthPanel extends JPanel
{
SouthPanel()
{
setLayout(new BorderLayout());
add(employeeDetailPanel,BorderLayout.CENTER);
add(actionButtonPanel,BorderLayout.SOUTH);
}
}

class AddPanel extends JPanel implements ActionListener
{
private JLabel titleLabel;
private JLabel empIdLabel;
private JTextField empIdTextField;
private JLabel nameLabel;
private JTextField nameTextField;
private JLabel dateLabel;
private JTextField dateOfBirthTextField;
private JLabel cityLabel;
private JComboBox<City> cityComboBox;
private JLabel genderLabel;
private ButtonGroup genderGroup;
private JRadioButton maleRadioButton;
private JRadioButton femaleRadioButton;
private JLabel salaryLabel;
private JTextField salaryTextField;
private JButton saveButton;
private JButton cancelButton;
AddPanel()
{
titleLabel=new JLabel("Add Employee");
container=getContentPane();
container.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));container.add(titleLabel);

}

public void actionPerformed(ActionEvent ev)
{} 
}       


public EmployeeCRUDUI()
{
super("Employee master");
employeeModel=new EmployeeModel();
employeesTable=new JTable(employeeModel);
employeesTable.setRowHeight(30);

employeesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
employeesTable.getColumnModel().getColumn(0).setPreferredWidth(25);
employeesTable.getColumnModel().getColumn(1).setPreferredWidth(25);
employeesTable.getColumnModel().getColumn(2).setPreferredWidth(350);
employeesTable.getTableHeader().setResizingAllowed(false);
employeesTable.getTableHeader().setReorderingAllowed(false);
employeesTable.setFont(new Font("Times New Roman",Font.PLAIN,18));
employeesTable.getTableHeader().setFont(new Font("Times New Roman",Font.BOLD,18));


employeesTablePane=new JScrollPane(employeesTable,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);


employeeDetailPanel=new EmployeeDetailPanel();
addButton=new JButton("Add");
editButton=new JButton("Edit");
deleteButton=new JButton("Delete");

actionButtonPanel=new ActionButtonPanel();
southPanel=new SouthPanel();
addPanel=new AddPanel();

container=getContentPane();
container.setLayout(new BorderLayout());
container.add(employeesTablePane,BorderLayout.CENTER);
container.add(southPanel, BorderLayout.SOUTH);





Dimension desktopDimension=Toolkit.getDefaultToolkit().getScreenSize();
this.setSize(1000,700);
this.setLocation(desktopDimension.width/2-this.getWidth()/2,desktopDimension.height/2-this.getHeight()/2);
this.setVisible(true);
this.setDefaultCloseOperation(EXIT_ON_CLOSE);


addEventListeners();

}

public void valueChanged(ListSelectionEvent event)
{
int x=employeesTable.getSelectedRow();
Employee employee=employeeModel.getEmployee(x);
employeeDetailPanel.setEmployee(employee);
}

public void actionPerformed(ActionEvent ev)
{
if(ev.getSource()==addButton)
{
this.container.remove(southPanel);
this.employeesTable.setEnabled(false);
this.container.add(addPanel,BorderLayout.SOUTH);
//following 2 lines are very imporant to update VIEW
this.container.revalidate();
this.container.repaint();
}
}




private void addEventListeners()
{
this.employeesTable.getSelectionModel().addListSelectionListener(this);
addButton.addActionListener(this);

}

}

class EmployeeCRUD
{
public static void main(String gg[])
{
EmployeeCRUDUI e=new EmployeeCRUDUI();
}
}

