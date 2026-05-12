class aadharCardNumberFormatException extends Exception
{
     public aadharCardNumberFormatException(String message)
{
    super(message);
}
}

class admitCardUtility
{
      public void printAdmitCard(int rollNumber,String aadharNumber) throws  aadharCardNumberFormatException
 {
   if(aadharNumber.length()!=12)
{
    aadharCardNumberFormatException acnfe;

 acnfe=new aadharCardNumberFormatException("Aadhar number should contain 12 digits");
throw acnfe;
}

System.out.println ("Something");
}
}

class psp
{
public static void main(String gg[])  throws  aadharCardNumberFormatException
 

{
try
     {
    int rollNumber=Integer.parseInt(gg[0]);
     String aadharNumber=gg[1];
      admitCardUtility acu=new admitCardUtility();
      acu.printAdmitCard(rollNumber,aadharNumber);
}catch(ArrayIndexOutOfBoundsException aiobe)
{
  System.out.println("You need to pass roll number and Aadhar number as arguement");
}
catch(NumberFormatException nfe)
{
System.out.println("Roll number should be an integer");
}
      System.out.println("Thank you");
}
}