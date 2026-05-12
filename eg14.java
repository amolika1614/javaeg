import java.io.*;
class eg14psp
{
      public static void main (String gg[])
{
     InputStreamReader isr;
  isr= new InputStreamReader(System.in);
BufferedReader br;
br=new BufferedReader(isr);
char m;
System.out.print("Enter a character: ");
try
{m=(char)br.read();
while(br.ready())
{
   br.read();
}
System.out.println("Character entered is : "+m);
System.out.print("Enter a character: ");
m=(char)br.read();
while(br.ready())
{
   br.read();
}

System.out.println("Character entered is : "+m);
System.out.println("Enter a String : ");
String k;
k=br.readLine();
System.out.println(k);
}catch(IOException ioe)
{
  System.out.println(ioe);
}
}


}