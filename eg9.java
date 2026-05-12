class aaa
{
   public void sam()
{
 System.out.println("Great");
}

public void tom()
{

}

}

class bbb extends aaa
{
   public void tom()
{
System.out.println("Cool");
}
}

class eg9psp
{
   public static void main(String gg[])
{
    aaa a;
a =new bbb();
a.sam();
a.tom();

}

}