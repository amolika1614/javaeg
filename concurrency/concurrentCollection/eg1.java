import java.util.List;
import java.util.concurrent.*;



class problemEg
{
     public static void main(String gg[])
{
     List<String> list=new CopyOnWriteArrayList<>();
     list.add("One");
     list.add("Two");
     list.add("Three");
     list.add("Four");

      Thread readerThread=new Thread(() ->{

       System.out.println("Reader thread stated");
        for(String str : list)
{
      System.out.println("Reader :"+str);
}
});

Thread writerThread=new Thread(() ->{

       System.out.println("Writer thread started");
       list.add("Five");
});
readerThread.start();
writerThread.start();

     try
{
       Thread.sleep(3000);
}catch(InterruptedException ie)
{
     throw new RuntimeException(ie);
}

System.out.println(list);

}

}