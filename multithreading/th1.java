class aaa implements Runnable
{
public aaa()
{
  Thread t;
t=new Thread(this);
t.start();
}

public void run()
{
for(int j=1001;j<=1050;++j)  System.out.print(j+" ");
}
}

class th1psp
{
public static void main (String gg[])
{
  aaa a;
a=new aaa();
for(int x=201;x<=250;++x)
{
System.out.print(x+" ");
}
}
}