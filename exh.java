class exhpsp
{
  public static void main(String gg[])
{   try
   {   int x=Integer.parseInt(gg[0]);
     int y=Integer.parseInt(gg[1]);
     int  z=x/y;
  System.out.println(z);
}catch(ArithmeticException ae)
{
    ae.printStackTrace();
}catch(ArrayIndexOutOfBoundsException aiob)
{
    System.out.println(aiob);
}
catch(NumberFormatException nfe)
{
    System.out.println(nfe);
}

System.out.println("Thank you");
}
}

