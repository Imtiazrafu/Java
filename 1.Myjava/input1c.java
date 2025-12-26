


import java.io.*;
class input1c{
public static void main(String args[]) throws IOException {

BufferedReader stdin  = new BufferedReader (new InputStreamReader(System.in));

        String s1,s2;
    	int num1,num2;

        s1=stdin.readLine();
        s2=stdin.readLine();

        num1=Integer.parseInt(s1);
        num2=Integer.parseInt(s2);

        System.out.println("Entered number is:"+num1);

        System.out.println("Entered number is:"+num2);
        }
  }
