class aaa extends Thread
{
 public aaa()
{
start();
}

public void run()
{
for( int j=1001;j<=1050;++j)
{
System.out.print(j+" ");
try
{
Thread.sleep(100); //100 milliseconds
}catch(InterruptedException ie)
{
System.out.println(ie);
}
}
}
}

class th8psp
{
public static void main(String gg[])
{
aaa a;
a=new aaa();
for(int i=201;i<=250;++i)
{
System.out.print(i+" ");
try
{
Thread.sleep(10);
}catch(InterruptedException ie)
{
System.out.println(ie);
}
}
try
{
a.join();
}catch(InterruptedException ie)
{
}
System.out.println("main is about to end");
}
}
