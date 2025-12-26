
import java.io.*;
class Labwork3{
public static void main(String args[]) throws IOException{

       BufferedReader stdin  = new BufferedReader (new InputStreamReader(System.in));

       System.out.print("Entered number is:");

               String s1;
               int num;
               s1=stdin.readLine();
               num=Integer.parseInt(s1);

       if (num>0&&num<100)
            {
	    if (num>=80&&num<=100)
               System.out.println("A+:");

            if (num>=75&&num<80)
    	       System.out.println("A:");

            if (num>=70&&num<75)
               System.out.println("A-:");

            if (num>=65&&num<70)
               System.out.println("b+:");

            if (num>=60&&num<65)
	       System.out.println("b+:");
  	    
            if (num>=55&&num<60)
	       System.out.println("b:");

	    if (num>=50&&num<55)
	       System.out.println("b-:");

			   if (num>=45&&num<50)
			       System.out.println("c:");

			   if (num>=40&&num<45)
			       System.out.println("d:");

			  if (num<40)
			       System.out.println("f:");

	           }

    	  else

              System.out.println(" number is out of range");


          }
 }
