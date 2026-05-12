import java.io.*;
class inputpsp
{
public static void main(String gg[])
{
  InputStreamReader isr=new InputStreamReader(System.in);
    BufferedReader br=new BufferedReader(isr);
    char m; 
      System.out.print("Enter a character : ");
   try       
  { m=(char)br.read();
     System.out.println("Character enter is :"+m);
while(br.ready())
{
 br.read();
}
System.out.print("Enter another character : ");
 m=(char)br.read();
System.out.println("Character enter is :"+m);
while(br.ready())
{
 br.read();
}
System.out.print("Enter a string : ");
String k;
k=br.readLine();
System.out.println(k);

    } catch(IOException ioe)
{
System.out.println(ioe);
}
}
}