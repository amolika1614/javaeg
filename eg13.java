class AadharCardNumberFormatException extends Exception 
{
       public AadharCardNumberFormatException(String message)
{
   super(message);
}

}


class AdmitCardUtility
{
     public void printAdmitCard(int Rollno, String aadharNumber)  throws AadharCardNumberFormatException
{
     if(aadharNumber.length()!=12)
{
     AadharCardNumberFormatException acnfe;
   acnfe=new AadharCardNumberFormatException("Aadhar number should be of lenght 12");
   throw acnfe;
}

System.out.println("Something");

}
}

class eg13psp
{
    public static void main(String gg[]) throws AadharCardNumberFormatException
{
    try
{
 int Rollno=Integer.parseInt(gg[0]);
   String aadharnumber=gg[1];
AdmitCardUtility acu;
acu=new AdmitCardUtility();
acu.printAdmitCard(Rollno,aadharnumber);
} catch(ArrayIndexOutOfBoundsException aioobe)
{
     System.out.println("You should give  roll number and Aadhar card number both");
}
catch(NumberFormatException nfe)
{
   System.out.println("Roll number should be integer");
}

System.out.println("Bye");

}

}




