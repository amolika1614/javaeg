import java.util.concurrent.CountDownLatch;
public class countdownlatch
{
public static void main(String gg[])
{
      CountDownLatch latch=new CountDownLatch(3);
      for(int i=1; i<=3 ; i++)
 {
       new Thread( ()->{
       System.out.println("Task completed by thread"+Thread.currentThread().threadId());
      latch.countDown();
}).start();

}

try
{
     latch.await();
    System.out.println("All tasks completed.Proceeding to the nextstep !");
}catch(InterruptedException e){
      throw new RuntimeException(e);
}
}
}