import java.util.*;

class stack2psp
{
public static void main (String gg[])
{
  Stack<Integer> stack=new Stack<Integer>();
stack.push(100);
stack.push(20);
stack.push(300);
stack.push(30);
System.out.println("Element at top:"+stack.peek());
while(!stack.empty())
{
System.out.println(stack.pop());
}

}
}