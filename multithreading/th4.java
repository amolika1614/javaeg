class cmn
{
   public String str;
 public void sam(String s)
{
   this.str=s;
  System.out.println(this.str);
try
{
  Thread.sleep(1000);
}catch(InterruptedException ie)
{
System.out.println(ie);
}
System.out.println(this.str);
}
}

class bbb extends Thread
{
    private cmn c;
 private String s;
bbb(cmn c,String s)
{
  this.c=c;
this.s=s;
start();
}

public void run()
{
synchronized(this.c)
{
  this.c.sam(this.s);
}
}
}

class th4psp
{
  public static void main (String gg[])
{
  cmn c=new cmn();
bbb b1=new bbb(c,"Hello");
bbb b2=new bbb(c,"Boys");
bbb b3=new bbb(c,"Girls");
}
}