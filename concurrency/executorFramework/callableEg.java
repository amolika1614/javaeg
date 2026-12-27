import java.util.concurrent.*;

//SUM
class Sum implements Callable<Integer>
{
     int stop;
    Sum(int v)
{
      this.stop=v;
}
@Override
public Integer call() throws Exception
{
         int sum=0;
    for(int i=0 ; i<=stop ; i++)
{
      sum+=i;
}

return sum;
}
}

//SQUAREROOT

class SquareRoot implements Callable<Double>
{
      int num;
    SquareRoot(int num)
{
     this.num=num;
}

@Override
public Double call() throws Exception
{
     return Math.sqrt(num);
}

}


//FACTORIAL

class Factorial implements Callable<Integer>
{
     int stop;

Factorial(int v)
{
    this.stop=v;
}

@Override
public Integer call() throws Exception
{
      int fact=1;
  for(int i=2 ;  i<=stop ; i++)
{
    fact*=i;
}

return fact;

}
}


class callableEg
{
    public static void main(String gg[]) throws ExecutionException,InterruptedException
{
      ExecutorService ex=Executors.newFixedThreadPool(3);
     System.out.println("Starting");
Future<Integer> sum=ex.submit(new Sum(10));
Future<Double>  squareRoot=ex.submit(new SquareRoot(16));
Future<Integer>   factorial=ex.submit(new Factorial(5));

System.out.println(sum.get());
System.out.println(squareRoot.get());
System.out.println(factorial.get());

ex.shutdown();
System.out.println("Completed");

}
}