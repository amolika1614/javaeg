import java.util.*;
import java.util.concurrent.*;
class SqrTransform extends RecursiveAction
{
      final int threshold = 2;
   int [] data;
  int start,end;

 SqrTransform(int [] data, int start , int end)
{
        this.data=data;
        this.start=start;
         this.end=end;

}

      @Override
      protected void compute()
{
      if((end-start)<threshold)
{
      for(int i=start ; i<end ; i++)
{
     data[i]=data[i]*data[i];
}
}else{
       int middle=(start+end) >>>1;
       invokeAll(new SqrTransform(data,start,middle),new SqrTransform(data,middle,end));
}


}
}



class arraypsp
{
   public static void main(String gg[])
{
      ForkJoinPool pool=new ForkJoinPool();
      int[] nums=new int[10];
    for(int i=0 ; i<nums.length ; i++)
{

        nums[i]=i;
}
    System.out.println("Original Array :: ");
   for(int i=0 ; i<nums.length ;i++)
{
       System.out.print(nums[i]+" ");
}
System.out.println();

SqrTransform task=new SqrTransform(nums, 0,nums.length);
pool.invoke(task);
for(int i=0 ; i<nums.length ;i++)
{
       System.out.print(nums[i]+" ");
}
System.out.println();


}


}