class aaa<pqr>
{
    private pqr i;
public void setData(pqr i)
{
   this.i=i;
}

public pqr getData()
{
 return this.i;
}
}

class eg15psp
{
 public static void main(String gg[])
{
   aaa<Integer> r=new aaa<Integer>();
  r.setData(11);
System.out.println(r.getData());

 aaa s=new aaa();
  s.setData("amolika");
System.out.println(s.getData());



}
}