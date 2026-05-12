class aaa extends Thread 
{
public aaa()
{
 start();
}

public void run()
{
for(int j=1001;j<=1050;++j)
{  System.out.print(j+" ");
try
{
Thread.sleep(100);
}catch(InterruptedException ie)
{
System.out.print(ie);
}
}
}
}

class th2psp
{
public static void main (String gg[])
{
  aaa a;
a=new aaa();
for(int x=201;x<=250;++x)
{
System.out.print(x+" ");
try
{
Thread.sleep(100);
}catch(InterruptedException ie)
{
System.out.print(ie);
}

}
}
}