import java.io.*;
import com.thinking.machines.io.*;
import java.util.*;
class DataException  extends Exception
{
     public DataException(String message)
{
super(message);
}
}

class Student  implements Comparable<Student>
{     private int rollNumber;
      private String name;
     private  char gender;
    private  long  familyIncome;
   
public  Student()
{
     this.rollNumber=0;
    this.name=" ";
   this.gender=(char)0;
   this.familyIncome=0;
}

public  void setRollNumber(int rollNumber)
{
   this.rollNumber=rollNumber;
}

public  int  getRollNumber()
{
  return this.rollNumber;
}

public void setName(String name)
{
  this.name=name;
}

public String  getName()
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

public void  setFamilyIncome(long familyIncome)
{
    this.familyIncome=familyIncome;
}

public long  getFamilyIncome()
{
   return this.familyIncome;
}

public   boolean equals(Object object)
{
     if(!(object instanceof Student))   return false;
    Student student=(Student)object;
    return this.rollNumber==student.rollNumber;
}

public int  compareTo(Student student)
{
    return this.rollNumber-student.rollNumber;
}
}




class StudentManager
{     private static   String dataFileName="Student.data"; 
      public  Student getByRollNumber(int rollNumber) throws DataException
{
if(rollNumber<=0) throw new DataException(rollNumber+ "does not exist.");

try
{
  Student student;
 File file=new File(dataFileName);
if(file.exists()==false) throw new DataException(rollNumber+ "does not exists.");

RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file,"rw");
if(randomAccessFile.length()==0)
{
   randomAccessFile.close();
throw new DataException(rollNumber+"does not exists");
}
int fRollNumber;
String fName;
char fGender;
long fFamilyIncome;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
fRollNumber=Integer.parseInt(randomAccessFile.readLine());
fName=randomAccessFile.readLine();
fGender=randomAccessFile.readLine().charAt(0);
fFamilyIncome=Long.parseLong(randomAccessFile.readLine());
if(fRollNumber==rollNumber)
{
   student=new Student();
   student.setRollNumber(fRollNumber);
  student.setName(fName);
  student.setGender(fGender);
  student.setFamilyIncome(fFamilyIncome);
 randomAccessFile.close();
return student;
}
}
randomAccessFile.close();
throw new DataException(rollNumber+"does not exists");
}catch(IOException ioException)
{
throw new DataException(ioException.getMessage());
}
}

public  boolean rollNumberExists(int rollNumber)
{
  if(rollNumber<=0)  return false;
try
{
 File file=new File(dataFileName);
if(file.exists()==false) return false;
RandomAccessFile randomAccessFile=new RandomAccessFile(file,"rw");

if(randomAccessFile.length()==0)
{
randomAccessFile.close();
return false;
}
int fRollNumber;
String fName;
char fGender;
Long fFamilyIncome;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
fRollNumber=Integer.parseInt(randomAccessFile.readLine());
fName=randomAccessFile.readLine();
fGender=randomAccessFile.readLine().charAt(0);
fFamilyIncome=Long.parseLong(randomAccessFile.readLine());
if(fRollNumber==rollNumber)
{
  randomAccessFile.close();
return true;
}
}
randomAccessFile.close();
return false;

}catch(IOException ioExcepton)
{
  return false;
}
}

public void add(Student student)  throws DataException
{
  int rollNumber=student.getRollNumber();
if(rollNumber<0) throw new DataException(rollNumber+"does not exists");

String name=student.getName();
char gender=student.getGender();
Long familyIncome=student.getFamilyIncome();
if(this.rollNumberExists(rollNumber) )throw new DataException(rollNumber+"exists");

try
{
  File file=new File(dataFileName);
RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file,"rw");
randomAccessFile.seek(randomAccessFile.length());

randomAccessFile.writeBytes(rollNumber+"\n");
randomAccessFile.writeBytes(name+"\n");
randomAccessFile.writeBytes(gender+"\n");
randomAccessFile.writeBytes(familyIncome+"\n");
randomAccessFile.close();
}catch(IOException ioException)
{
   throw new DataException(ioException.getMessage());
}
}


public List<Student> getAll() throws DataException
{
      List<Student> students;
students=new  ArrayList<Student>();

try
{
   Student student;
File file=new File(dataFileName);
if(file.exists()==false)  return students;
RandomAccessFile randomAccessFile=new RandomAccessFile(file,"rw");

if(randomAccessFile.length()==0)
{
 randomAccessFile.close();
return students;
}
int fRollNumber;
String fName;
char fGender;
long fFamilyIncome;
while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
   fRollNumber=Integer.parseInt(randomAccessFile.readLine());
  fName=randomAccessFile.readLine();
fGender=randomAccessFile.readLine().charAt(0);
fFamilyIncome=Long.parseLong(randomAccessFile.readLine());
student=new Student();
student.setRollNumber(fRollNumber);
student.setName(fName);
student.setGender(fGender);
student.setFamilyIncome(fFamilyIncome);
students.add(student);
}
randomAccessFile.close();
}catch(IOException ioException)
{
throw new DataException(ioException.getMessage());
}
return students;
}

public void update(Student student) throws DataException
{
   int rollNumber=student.getRollNumber();
if(rollNumber<=0) throw new DataException("Invalid roll number: "+rollNumber);
String name=student.getName();
char gender=student.getGender();
long familyIncome=student.getFamilyIncome();
if(this.rollNumberExists(rollNumber)==false) throw new DataException(rollNumber+"does not exists");
try
{
    File fhaltuFile=new File("fhaltu.tmp");
if(fhaltuFile.exists())  fhaltuFile.delete();
File file=new File(dataFileName);
RandomAccessFile fhaltuRandomAccessFile=new RandomAccessFile(fhaltuFile,"rw");
RandomAccessFile randomAccessFile=new RandomAccessFile(file,"rw");

int fRollNumber;
String fName;
char fGender;
Long fFamilyIncome;

while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
   fRollNumber=Integer.parseInt(randomAccessFile.readLine());
fName=randomAccessFile.readLine();
fGender=randomAccessFile.readLine().charAt(0);
fFamilyIncome=Long.parseLong(randomAccessFile.readLine());
if(rollNumber!=fRollNumber)
{
fhaltuRandomAccessFile.writeBytes(fRollNumber+"\n");
fhaltuRandomAccessFile.writeBytes(fName+"\n");
fhaltuRandomAccessFile.writeBytes(fGender+"\n");
fhaltuRandomAccessFile.writeBytes(fFamilyIncome+"\n");
}
else
{
fhaltuRandomAccessFile.writeBytes(rollNumber+"\n");
fhaltuRandomAccessFile.writeBytes(name+"\n");
fhaltuRandomAccessFile.writeBytes(gender+"\n");
fhaltuRandomAccessFile.writeBytes(familyIncome+"\n");
}
}
randomAccessFile.seek(0);
fhaltuRandomAccessFile.seek(0);
while(fhaltuRandomAccessFile.getFilePointer()<fhaltuRandomAccessFile.length())
{
randomAccessFile.writeBytes(fhaltuRandomAccessFile.readLine()+"\n");
}
randomAccessFile.setLength(fhaltuRandomAccessFile.length());
fhaltuRandomAccessFile.setLength(0);
fhaltuRandomAccessFile.close();
randomAccessFile.close();
}catch(IOException ioException)
{
    throw new DataException(ioException.getMessage());
}
}

public void delete(int rollNumber) throws DataException
{
   if(rollNumber<=0) throw new DataException("Invalid roll number: "+rollNumber);
if(this.rollNumberExists(rollNumber)==false) throw new DataException(rollNumber+"does not exists");
try
{
    File fhaltuFile=new File("fhaltu.tmp");
if(fhaltuFile.exists())  fhaltuFile.delete();
File file=new File(dataFileName);
RandomAccessFile fhaltuRandomAccessFile=new RandomAccessFile(fhaltuFile,"rw");
RandomAccessFile randomAccessFile=new RandomAccessFile(file,"rw");

int fRollNumber;
String fName;
char fGender;
Long fFamilyIncome;

while(randomAccessFile.getFilePointer()<randomAccessFile.length())
{
   fRollNumber=Integer.parseInt(randomAccessFile.readLine());
fName=randomAccessFile.readLine();
fGender=randomAccessFile.readLine().charAt(0);
fFamilyIncome=Long.parseLong(randomAccessFile.readLine());
if(rollNumber!=fRollNumber)
{
fhaltuRandomAccessFile.writeBytes(fRollNumber+"\n");
fhaltuRandomAccessFile.writeBytes(fName+"\n");
fhaltuRandomAccessFile.writeBytes(fGender+"\n");
fhaltuRandomAccessFile.writeBytes(fFamilyIncome+"\n");
}
}
randomAccessFile.seek(0);
fhaltuRandomAccessFile.seek(0);
while(fhaltuRandomAccessFile.getFilePointer()<fhaltuRandomAccessFile.length())
{
randomAccessFile.writeBytes(fhaltuRandomAccessFile.readLine()+"\n");
}
randomAccessFile.setLength(fhaltuRandomAccessFile.length());
fhaltuRandomAccessFile.setLength(0);
fhaltuRandomAccessFile.close();
randomAccessFile.close();
}catch(IOException ioException)
{
    throw new DataException(ioException.getMessage());
}
}

}

class StudentUI
{   
 public void add()
{      StudentManager studentManager =new StudentManager();
       Student student;
       System.out.println("Student(Add Module)");
       int rollNumber;
      String name;
      char gender;
      long familyIncome;
      rollNumber=Keyboard.readInt("Enter roll number: ");
     if(rollNumber==0)
{   
System.out.println("Invalid roll number");
return;
}

try
{
     student=studentManager.getByRollNumber(rollNumber);
System.out.println("That roll number alloted to"+student.getName());
return;
}catch(DataException dataException)
{
}

name=Keyboard.readString("Enter name: ");
name=name.trim();
if(name.length()==0)
{
  System.out.println("Name required");
return;
}

gender=Keyboard.readChar("Enter gender(M/F): ");
if(gender!='m' &&  gender!='M'  &&   gender!='F'  &&  gender!='f')
{
System.out.println("Invalid gender");
return;
}

familyIncome=Keyboard.readLong("Enter family income: ");
if(familyIncome<0)
{
   System.out.println("Invalid family income");
return;
}

char yesNo;
yesNo=Keyboard.readChar("Add(Y/N): ");
if (yesNo=='y' || yesNo=='Y')
{
     student=new Student();
student.setRollNumber(rollNumber);
student.setName(name);
student.setGender(gender);
student.setFamilyIncome(familyIncome);

try
{
   studentManager.add(student);
}catch(DataException dataException)
{
  System.out.println(dataException.getMessage());
  System.out.println("Student not added");
}
}
else
{
System.out.println("Student not added");
}
}

public void edit()
{
System.out.println("Student(Edit Module)");
int rollNumber;
String name;
char gender;
long familyIncome;
Student student=null;
rollNumber=Keyboard.readInt("Enter roll number: ");
if (rollNumber<0)
{
System.out.println("Invalid input");
return;
}
StudentManager studentManager=new StudentManager();
try
{
student=studentManager.getByRollNumber(rollNumber);
}catch(DataException dataException)
{
System.out.println(dataException.getMessage());
}
System.out.println("Name: "+student.getName());
System.out.println("Gender: "+student.getGender());
System.out.println("Family income: "+student.getFamilyIncome());
char yesNo;
yesNo=Keyboard.readChar("Edit(Y/N) : ");
if(yesNo!='Y' && yesNo!='y')
{
System.out.println("Student not edited");
return;
}
name=Keyboard.readString("Enter name: ");
name=name.trim();
if(name.length()==0)
{
  System.out.println("Name required");
return;
}

gender=Keyboard.readChar("Enter gender(M/F): ");
if(gender!='m' &&  gender!='M'  &&   gender!='F'  &&  gender!='f')
{
System.out.println("Invalid gender");
return;
}

familyIncome=Keyboard.readLong("Enter family income: ");
if(familyIncome<0)
{
   System.out.println("Invalid family income");
return;
}

char YesNo;
YesNo=Keyboard.readChar("Edit(Y/N): ");
if (YesNo=='y' || YesNo=='Y')
{
     student=new Student();
student.setRollNumber(rollNumber);
student.setName(name);
student.setGender(gender);
student.setFamilyIncome(familyIncome);

try
{
   studentManager.update(student);
System.out.println("Student updated");
}catch(DataException dataException)
{
  System.out.println(dataException.getMessage());
  System.out.println("Student not updated");
}
}
else
{
System.out.println("Student not updated");
}


}

public void delete()
{
System.out.println("Student(Delete Module)");
int rollNumber;
String name;
char gender;
long familyIncome;
Student student=null;
rollNumber=Keyboard.readInt("Enter roll number: ");
if (rollNumber<0)
{
System.out.println("Invalid input");
return;
}
StudentManager studentManager=new StudentManager();
try
{
student=studentManager.getByRollNumber(rollNumber);
}catch(DataException dataException)
{
System.out.println(dataException.getMessage());
}
System.out.println("Name: "+student.getName());
System.out.println("Gender: "+student.getGender());
System.out.println("Family income: "+student.getFamilyIncome());
char yesNo;
yesNo=Keyboard.readChar("Delete(Y/N) : ");
if(yesNo!='Y' && yesNo!='y')
{
System.out.println("Student not deleted");
return;
}


try
{
   studentManager.delete(rollNumber);
System.out.println("Student deleted");
}catch(DataException dataException)
{
  System.out.println(dataException.getMessage());
  System.out.println("Student not deleted");
}



}

public void find()
{   
int rollNumber;
System.out.println("Student(View Module)");
rollNumber=Keyboard.readInt("Enter roll number");
StudentManager studentManager=new StudentManager();
try
{
 Student student=studentManager.getByRollNumber(rollNumber);
System.out.println("Name:"+student.getName());
System.out.println("Gender:"+student.getGender());
System.out.println("FamilyIncome:"+student.getFamilyIncome());
}catch(DataException  dataException)
{
System.out.println(dataException.getMessage());
}
}

public void printAll()
{
try
{
System.out.println("Student(View Module)");
StudentManager studentManager=new StudentManager();
List<Student> students=studentManager.getAll();
if(students.size()==0)
{
  System.out.println("No Students");
   return;
}
int i;
Student student;
for(i=0;i<students.size();i++)
{
student=students.get(i);
System.out.println("Roll number :"+student.getRollNumber());
System.out.println("Name :"+student.getName());
System.out.println("Gender :"+student.getGender());
System.out.println("Family Income"+student.getFamilyIncome());
}
   }catch(DataException dataException)
{
System.out.println(dataException.getMessage());
}
}
}

class  StudentApplication
{
public static void main(String gg[])
{   StudentUI   studentUI =new StudentUI();
     int choice;
     while(true)
{    System.out.println("Options");
     System.out.println("-------------");
   System.out.println("1.Add student");
System.out.println("2.Edit student");
System.out.println("3.Delete student");
System.out.println("4.Find student");
System.out.println("5.Print Details");
System.out.println("6.Exit");
choice=Keyboard.readInt("Enter choice: ");
if(choice==1)   studentUI.add();
else if(choice==2) studentUI.edit();
else if(choice==3) studentUI.delete();
else if(choice==4) studentUI.find();
else if(choice==5) studentUI.printAll();
else
{
 System.out.println("Invalid choice");
}
   } 
}
}