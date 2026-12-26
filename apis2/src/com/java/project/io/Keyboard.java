package com.java.project.io;
import java.io.*;


public class Keyboard
{
       private Keyboard()
{
}

     public static String readString()
{
         try
{
           BufferedReader bufferedReader;
      bufferedReader= new BufferedReader(new InputStreamReader(System.in));
      return  bufferedReader.readLine();
}catch(IOException ioe)
{
    return " ";
}

}

public static String readString(String prompt)
{
     System.out.println(prompt);
      return   readString();
}


public static  long readLong()
{
      return Long.parseLong(readString());
}


public static long readLong(String prompt)
{
     System.out.println(prompt);
      return   Long.parseLong(readString());
}


public static int readInt()
{
    return Integer.parseInt(readString());
}

public static int readInt(String prompt)
{
     System.out.println(prompt);
    return Integer.parseInt(readString());
   
}

public static short readShort()
{
    return Short.parseShort(readString());
}

public static short readShort(String prompt)
{
     System.out.println(prompt);
    return Short.parseShort(readString());
   
}

public static double readDouble()
{
    return Double.parseDouble(readString());
}

public static double readDouble(String prompt)
{
     System.out.println(prompt);
    return Double.parseDouble(readString());
   
}

public static float readFloat()
{
    return Float.parseFloat(readString());
}

public static float readFloat(String prompt)
{
     System.out.println(prompt);
    return Float.parseFloat(readString());
   
}

public static char readChar()
{
    return readString().charAt(0);
}

public static char readChar(String prompt)
{
     System.out.println(prompt);
    return readString().charAt(0);
   
}

public static boolean readBoolean()
{
    return Boolean.parseBoolean(readString());
}

public static boolean readBoolean(String prompt)
{
     System.out.println(prompt);
    return Boolean.parseBoolean(readString());
   
}


}