class cdlpsp
{
       public static void main(String gg[])
{     if(gg.length<=1)
        {
         System.out.println("Nothing to sort");
        }


    int e,f;
    String g;
      for( e=0; e<=gg.length-2; e++)
{
     for( f=e+1; f<=gg.length-1;f++)
{
      if(gg[f].toUpperCase().compareTo(gg[e].toUpperCase())<0)
{
         g=gg[e];
         gg[e]=gg[f];
         gg[f]=g;        
}
}
}
    int i;
        System.out.println(gg.length);
      for (i=0; i<=gg.length ; i++)
{
 System.out.println(gg[i]);
}
}
}