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

class mappsp
{
public static void main(String gg[])
{
Student s1=new Student(101,"Ramesh");
Student s2=new Student(102,"Suresh");
Student s3=new Student(66,"Mohit");
Student s4=new Student(77,"Lokesh");
Student s5=new Student(833,"Sachin");
Student s6=new Student(66,"Rakesh");
Map<Integer,Student> m=new HashMap<>();
m.put(s1.getRollNumber(),s1);
System.out.println(1);
m.put(s2.getRollNumber(),s2);
System.out.println(2);

m.put(s3.getRollNumber(),s3);
System.out.println(3);

m.put(s4.getRollNumber(),s4);
System.out.println(4);

m.put(s5.getRollNumber(),s5);
System.out.println(5);

m.put(s6.getRollNumber(),s6);
System.out.println(6);

System.out.println(m.size());
System.out.println(m.containsKey(102));
System.out.println(m.containsKey(3939));
Student r=m.get(833);
System.out.println(r.getRollNumber()+","+r.getName());
m.remove(66);
System.out.println(m.size());

r=m.get(1302);
if(r!=null)
{
System.out.println(r.getRollNumber()+","+r.getName());
}
else
{
System.out.println("1302 does not exist");
}

Iterator <Integer>  iterator=m.keySet().iterator();
while(iterator.hasNext())
{
Integer key = iterator.next();
System.out.println(key);
System.out.println(m.get(key));
}

}
}
/*
Learn how to iterate the map and extract key value pairs
*/