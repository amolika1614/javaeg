class eg6psp
{
   public static void main(String gg[])
{
    int x,y,z;
try{  x=Integer.parseInt(gg[0]);
y=Integer.parseInt(gg[1]);
z=x/y;
System.out.println("Result : "+z);
} catch(Exception e)
{
System.out.println(e.getMessage());
}
catch(NumberFormatException nfe)
{
System.out.println(nfe.getMessage());
}
catch(ArrayIndexOutOfBoundsException aioobe)
{
System.out.println(aioobe.getMessage());
}
System.out.println("Code ends");
}
}