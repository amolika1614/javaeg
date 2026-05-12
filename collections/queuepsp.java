import java.util.*;
class queuepsp
{
public static void main(String gg[])
{
Queue<Integer> a=new LinkedList<>();
a.add(10);
a.add(20);
a.add(30);
a.add(50);
a.add(400);
System.out.println("size of queue is :"+a.size());
System.out.println("Top element of queue is : "+a.element());
while(a.isEmpty()==false)
{
System.out.println(a.poll());
}
}
}