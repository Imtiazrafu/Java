

import java.io.*;

class String7 {
public static void main(String args[])throws IOException{

       StringBuffer s=new StringBuffer("Hello");

       System.out.println(s);

       System.out.println(s.length());

       System.out.println(s.capacity());

       System.out.println(s.charAt(1));

       s.setCharAt(1,'i');

       System.out.println(s);

       s.setLength(2);

       System.out.println(s);
       }
}
