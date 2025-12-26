

import java.io.*;
class HelloWorld
{
        public static void main (String args[]) throws IOException

        {
			 InputStreamReader isr = new InputStreamReader( System.in );
			 BufferedReader stdin = new BufferedReader( isr );

			 System.out.print( "Type 10 numbers: " );

			 String input = stdin.readLine();

			 int actualNumber=Integer.parseInt(input);
			 int divNumber=actualNumber/10;
			 System.out.println( "input = " + divNumber );
        }
}