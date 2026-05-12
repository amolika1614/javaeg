class aaa
{
   public void tom()
{
}
}

class bbb extends aaa
{
  public void sam()
{

}
}

class eg8psp
{
   public static void main(String gg[])
{
   aaa a;
a=new aaa();
a.tom();
a.sam();  //incorrect

bbb b;
b=new bbb();
b.tom();
b.sam();

aaa c;
c=new bbb();
c.tom();
c.sam(); //incorrect

bbb d;
d=new aaa(); //incorrect


}

}