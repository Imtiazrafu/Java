

import java.io.*;
class Array4{
public static void main(String args[]) throws IOException {

       BufferedReader stdin  = new BufferedReader (new InputStreamReader(System.in));

           System.out.println("enter array:");

    	   String S;
    	   int num[] = new int[5];

    	   for(int i=0;i<5;i++)
    	        {
    	        S=stdin.readLine();
    	        num[i] =Integer.parseInt(S);
	            }

           int sum=0;
           for(int i=0;i<5;i++)
				sum=sum+num[i];
   		   System.out.println("sum of the array="+sum);

      }

 }