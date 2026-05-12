class aaa
{
    public aaa()
{  
  System.out.println("Default Constructor");
System.out.println("God is great");

}

public aaa(int e)
{  this();
   System.out.println("parameterized  Constructor");
System.out.println("Ujjain is the city of  Gods");
System.out.println("Cool");

}


}

class eg12psp
{
  public static void main(String gg[])
{
    System.out.println("Begins");
aaa a=new aaa(2);
System.out.println("End");
}

}