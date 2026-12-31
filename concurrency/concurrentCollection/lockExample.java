import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

class Greeting
{
   ReentrantLock l=new ReentrantLock();
      public void wish(String name)
{
     if(  l.tryLock())
  {                    for(int i=0 ; i<5 ; i++)
                 {
                                              try
                                   {
                                                Thread.sleep(2000);
                                                System.out.println("Hello  "+name);
                                   }catch(InterruptedException e)
                                     {
                                                 throw new RuntimeException(e);
                                       }
                 }l.unlock();
    }else
      { 
              System.out.println("Koi baat nhi "+ name);}
       }
 }



class MyThread extends Thread
{
     Greeting greet ;
    String name;
MyThread(Greeting greet,String name)
{
      this.greet=greet;
    this.name=name;
}
public void run()
{
    greet.wish(name);
}
}


class lockpsp
{
    public static void main(String gg[])
{
     Greeting greet=new Greeting();
  MyThread t1=new MyThread(greet,"Amolika");
  MyThread t2=new MyThread(greet,"Bhavesh");
t1.start();
t2.start();

}

}