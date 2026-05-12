class pattern
{
public static void main(String args[])
{
//pattern1   triangle without nested loop
int n=4;
String s="";
for(int i=0;i<n;i++)
{
    s+="*";
   System.out.println(s);
}

System.out.println();
//pattern2 square

for(int i=0;i<n;i++)
{
for(int j=0;j<n;j++)
{
System.out.print("*");
}
System.out.println();
}


}
}