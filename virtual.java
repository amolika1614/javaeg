class aaa
{
public void sam()
{
System.out.println("Great");
}

}

class bbb  extends aaa
{
 public void tom()
{
System.out.println("Cool");
}
}

class virtualpsp
{
public static void main(String gg[])
{
aaa a;
a=new bbb();
a.sam();
a.tom();
}
}