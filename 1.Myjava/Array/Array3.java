

import java.io.*;
class Array3{
public static void main (String args[]) throws IOException{

       BufferedReader stdin  = new BufferedReader (new InputStreamReader (System.in));

           System.out.println("enter array:");

    	   String S;
    	   int num[] = new int[5];

    	   for(int i=0;i<5;i++)
    	      {
    	      S=stdin.readLine();
    	      num[i] =Integer. parseInt(S);
              }

           System.out.print("Array is:");

           for(int i=0;i<5;i++)

               System.out.print( num[i ] + ", ");

           System.out.println();

	   }
}
