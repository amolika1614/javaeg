import com.thinking.machines.io.* ;
class   testkeyboard
{
     public static void main(String gg[])
{
    String a;
a=Keyboard.readString("Enter a string: ");

int  b;
b=Keyboard.readInt("Enter a integer: ");

long c;
c=Keyboard.readLong("Enter a Long: ");


short d;
d=Keyboard.readShort("Enter a short: ");


byte e;
e=Keyboard.readByte("Enter a byte: ");


double f;
f=Keyboard.readDouble("Enter a Double: ");


float g;
g=Keyboard.readFloat("Enter a float: ");


char h;
h=Keyboard.readChar("Enter a character: ");


boolean i;
i=Keyboard.readBoolean("Enter a boolean: ");




System.out.println(a);

System.out.println(b);
System.out.println(c);
System.out.println(d);
System.out.println(e);
System.out.println(f);
System.out.println(g);
System.out.println(h);
System.out.println(i);

}

}