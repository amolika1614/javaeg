final class Dog
{
 public void bark()
{
 System.out.println("Bhow Bhow");
}

public void name()
{
 System.out.println("Tommy");
}

}

class GermanShepard extends Dog
{
public void bark()
{
 System.out.println("Meow meow");
}

   public void jump()
{
System.out.println("jump jump");
}

public void name ()
{
System.out.println("Bruno");
}

}

class eg2psp
{
   public static void main(String gg[])
{
   GermanShepard g=new 	GermanShepard();
  g.bark();
g.jump();
g.name();

}
}