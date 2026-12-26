import com.java.project.io.*;
import java.io.* ;
import java.util.*;

class DataException extends Exception
{
         public DataException(String message)
{
        super(message);
}
}


class Student  implements Comparable<Student>
{
     private  int rollNumber;
     private  String name;
       private char gender;
      private long familyIncome;

public Student()
{
      this. rollNumber=0;
       this.name=" ";
      this.gender=(char)0;
       this.familyIncome=0;
}

public void setRollNumber(int rollNumber)
{
  this.rollNumber=rollNumber;
}

public int getRollNumber()
{
  return this.rollNumber;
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

public void setFamilyIncome(long familyIncome)
{
  this.familyIncome=familyIncome;
}


public long getFamilyIncome()
{
return this.familyIncome;
}

public boolean equals(Object e)
{
   if(!(e instanceOf Student))  return false;
   Student student=(Student) e;
return this.rollNumber==e.rollNumber;

}

public int compareTo(Student student)
{
  return this.rollNumber-student.rollNumber;
}


}



//-------------Student class ends





class StudentManager
{
      private static String dataFileName="student.data";

     public Student getByRollNumber(int rollNumber) throws DataException
{
      if(rollNumber<0) throws new DataException(rollNumber+"does not exist .");
   
     try
{
     Student student;
      File file=new File(dataFileName);
    if(file.exists()==false) throws new DataException (rollNumber+"does not exists .");
     RandomAccessFile randomAccessFile;
randomAccessFile=new RandomAccessFile(file,"rw");
if(randomAccessFile.length()==0)
{
      randomAccessFile.close();
     throw new DataException(rollNumber+"does not exists.");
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
throw new DataException(rollNumber +"does not exists.");

}catch(IOException ioException)
{
    throw new DataException(ioException.getMessage());
}
}
       public void add()
{

}



public  boolean rollNumberExists()
{

}


public List<Student>printAll()
{

}


public void update()
{


}


public void delete()
{



}


}

//---------StudentManager class ends here



class StudentUI
{
      public void add()
{

}


public void edit()
{

}


public Student find()
{

}


public  List<Student> printAll()
{

}


public void delete()
{


}





}

//------StudentUI ends here


class StudentApplication
{
           public static void main(String gg[])
{
       StudentUI studentUI=new StudentUI();
       int choice;
       while(true)
{
     System.out.println("Options");
     System.out.println("-----------------------------------");
     System.out.println("1.Add student ");
     System.out.println("2.Edit student");
     System.out.println("3.Delete student");
     System.out.println("4.Find student");
     System.out.println("5.Print students data");
     System.out.println("6.Exit");
     choice=Keyboard.readInt("Enter your choice : ");


  if(choice==1)   studentUI.add();
else if(choice==2)   studentUI.edit();
else if(choice==3)   studentUI.delete();
else if(choice==4)   studentUI.find();
else if(choice==5)   studentUI.printAll();
else if(choice==6)   break;
else
{
    System.out.println("Invalid choice");
}
}


}

}
