class abcd
{
  public int divide(int e,int f)
{
  return e/f;
}
}

class pqr
{
  public int calculate(int a,int b)
{
   int r;
abcd c=new abcd();
r=c.divide(a,b);
return r;

}

}

class eg7psp
{
   public static void main (String gg[])
{
 int x,y,z;
x=10;
y=0;
try
{
pqr p=new pqr();
z=p.calculate(x,y);
System.out.println("Result :"+z);
}catch(Exception e)
{
   System.out.println(e.getMessage());
}
System.out.println("code ends");
}

}