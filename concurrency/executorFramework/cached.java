import java.util.concurrent.*;

class cached
{
       public static void main(String [] gg)
{
      ExecutorService ex=Executors.newCachedThreadPool();
     for(int i=0 ; i<=10 ; i++)
{
      ex.execute(new Task(i));
}
  ex.shutdown();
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