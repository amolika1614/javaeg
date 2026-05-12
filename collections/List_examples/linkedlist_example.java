import java.util.*;

class IntegerListProcessor
{
public void process(Integer i )
{
System.out.println("Integer is: "+i);
}
}

class linkedlistpsp
{
public static void main(String gg[])
{
List<Integer> list=new LinkedList<Integer>();
list.add(100);
list.add(200);
list.add(50);
list.add(30);
list.add(2,2423);
list.add(503);
list.add(-20);
System.out.println("Size of list is :"+list.size());

System.out.println("first type of looping");
int x;
for(x=0;x<list.size();++x)
{
System.out.println(list.get(x));
}

System.out.println("----------------------------");
list.remove(3);
System.out.println("Second way of looping");
System.out.println("Size of list is :"+ list.size());
for(Integer i:list)
{
System.out.println(i);
}

System.out.println("------------------------------");
Integer iii=503;
list.remove(iii);
System.out.println("Third way of looping");
System.out.println("Size of list is :"+ list.size());
Iterator<Integer>iter=list.iterator();
while(iter.hasNext())
{
System.out.println(iter.next());
}

System.out.println("-------------------------------");
System.out.println("Fourth way of looping");
System.out.println("Size of list is:"+list.size());
IntegerListProcessor ilp=new IntegerListProcessor();
list.stream().forEach(ilp::process);

} 
}
