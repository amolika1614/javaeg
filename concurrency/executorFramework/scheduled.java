import java.util.concurrent.*;
class scheduled
{
       public static void main(String [] gg)
{
      ScheduledExecutorService ex = Executors.newScheduledThreadPool(3);

     ex.scheduleAtFixedRate(new Task(9) ,3 , 1, TimeUnit.SECONDS);
}
    
}


class Task  implements Runnable
{
     int taskId;
   Task(int taskId)
{
     this.taskId=taskId;
}

public void run()
{
   System.out.println("Task"+taskId+" is running on thread : " + Thread.currentThread().getName());

}
}