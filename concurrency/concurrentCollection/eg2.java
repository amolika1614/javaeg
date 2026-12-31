import java.util.*;
import java.util.concurrent.*;


class eg2psp
{
     public static void main(String gg[])
{
        Map<String,Integer> map= new ConcurrentHashMap<>();
        map.put("One",1);
        map.put("Two",2);
        map.put("Three",3);
        map.put("Four",4);
           

        /* Thread readerThread= new Thread(()->{
              
               for(String key : map.keySet())
              {
                   System.out.println("Key"+ key +",Value : "+ map.get(key));
              }

      });

      readerThread.start(); */

Thread writerThread=new Thread( () ->{
      map.put("Five",5);

});
     writerThread.start();

System.out.println(map);
}
}