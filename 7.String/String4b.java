

import java.io.*;

class String4b {
public static void main(String args[])throws IOException{

       String S="Hello Java World";

       int start=6;
       int end=10;

       char C[]=new char [end-start];
       S. getChars (start,end,C,0);

       System.out.println(C);

       System.out.println(C[1]);

	     }
}
