class CommonMedium
{
    private int num;
public void setNum(int num)
{
   this.num=num;
System.out.println("Produced : "+ this.num);
}

public int getNum()
{
   System.out.println("Consumed : "+this.num);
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
class th5psp
{
public static void main (String gg[])
{
    CommonMedium cm=new CommonMedium();
    Producer p=new Producer(cm);
    Consumer c=new Consumer(cm);
}
}