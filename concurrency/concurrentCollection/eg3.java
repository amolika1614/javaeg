import java.util.*;
import java.util.concurrent.*;


class eg3psp
{
     public static void main(String gg[])
{
        Set<String> set= new CopyOnWriteArraySet<>();
       set.add("One");
        set.add("Two");
      set.add("Three");
        set.add("Four");
           

         Thread readerThread= new Thread(()->{
              
               for(String element : set)
              {
                   System.out.println("Element : "+element);
              }

      });

      readerThread.start(); 

Thread writerThread=new Thread( () ->{
System.out.println("Modification");
      set.add("Five");

});
     writerThread.start();

System.out.println(set);
}
}