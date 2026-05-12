//set of unique elements
import java.util.*;
class Student implements Comparable<Student>
{
private int rollNumber;
private String name;
public Student()
{
this.rollNumber=0;
this.name="";
}

public Student(int rollNumber,String name)
{
this.setRollNumber(rollNumber);
this.setName(name);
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

public boolean equals(Object obj)
{
if(!(obj instanceof Student)) return false;
Student stud=(Student)obj;
System.out.println("equals got called for : "+this.rollNumber+" and received : "+ stud.rollNumber);
return this.rollNumber==stud.rollNumber;
}

public int compareTo(Student s)
{
System.out.println("compareTo got called for "+this.rollNumber+" and received : "+s.rollNumber);
return this.rollNumber-s.rollNumber;
}

public int hashCode()
{
System.out.println("hashCode got called for : "+this.rollNumber);
return this.rollNumber;
}
}

class setpsp
{
public static void main(String gg[])
{
Student s1=new Student(101,"Ramesh");
Student s2=new Student(102,"Suresh");
Student s3=new Student(66,"Mohit");
Student s4=new Student(77,"Lokesh");
Student s5=new Student(833,"Sachin");
Student s6=new Student(66,"Rakesh");
Set<Student> ss=new HashSet<>();
ss.add(s1);
System.out.println("1");
ss.add(s2);
System.out.println("2");
ss.add(s3);
System.out.println("3");
ss.add(s4);
System.out.println("4");
ss.add(s5);
System.out.println("5");
ss.add(s6);
System.out.println("6");
System.out.println("Size of set is : "+ss.size());
Student s7=new Student(102,"Gopal");
if(ss.contains(s7))
{
System.out.println("102  exists");
}
else
{
System.out.println("102 does not exist");
}
ss.remove(s7);
System.out.println("Size of set is : " +ss.size());
Iterator<Student> i=ss.iterator();
Student kk;
while(i.hasNext())
{
kk=i.next();
System.out.println(kk.getRollNumber()+","+kk.getName());
}

}
}