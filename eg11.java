class aaa
{
    private int x=203;
private static int y=53;

public void sam()
{
     System.out.println(x);
   System.out.println(y);

}

static public void tom()
{
    
   System.out.println(y);

}


}

class eg11psp
{
     public static void main(String gg[])
{  aaa.tom();
     aaa a=new aaa();
 a.sam();
a.tom();
}

}