import java.util.concurrent.*;

class ExecutorExample
{
   public static void main(String [] args) 
{
     ExecutorService ex=Executors.newFixedThreadPool(5);
      for(int i=1 ; i<=10 ; i++)
{
     ex.execute(new Task(i));
}

ex.shutdown();
}
}

class Task implements Runnable
{
      int taskId;
    Task(int taskId)
{
      this.taskId=taskId;
}

@Override
public void run()
{
     System.out.println("Task"+taskId+"is running on thread: "+Thread.currentThread().getName());
}
}