class CommonMedium
{
    private int num;
private boolean flag=false;
 synchronized public void setNum(int num)
{  if(flag==true)
{
    try
{
wait();
}catch(InterruptedException ie)
{
}
}
  this.num=num;
System.out.println("Produced : "+ this.num);
flag=true;
notify();
}

synchronized public int getNum()
{

    if(flag==false)
{
  try
{
wait();
}catch(InterruptedException ie)
{
}
}
   System.out.println("Consumed : "+this.num);
flag=false;
notify();
    return this.num;
}
}


class Producer extends Thread
{
    private CommonMedium cmn;
   public Producer(CommonMedium cmn)
{
this.cmn=cmn;
this.start();
}

public void run()
{    for(int e=501;e<=550;e++)
{
  this.cmn.setNum(e);
}
}

}


class Consumer extends Thread
{
    private CommonMedium cmn;
 public Consumer (CommonMedium cmn)
{
this.cmn=cmn;
this.start();
}

public void run()
{
   int x,y;
for(x=0;x<50;x++)
{
  y=this.cmn.getNum();
}
}

}
class th6psp
{
public static void main (String gg[])
{
    CommonMedium cm=new CommonMedium();
    Producer p=new Producer(cm);
    Consumer c=new Consumer(cm);
}
}