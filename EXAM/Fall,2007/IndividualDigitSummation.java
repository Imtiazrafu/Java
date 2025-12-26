import java.io.*;


class IndividualDigitSummation
{
	public static void main(String args[])throws IOException
	{

		 InputStreamReader isr = new InputStreamReader( System.in );

		 // 2. Create a BufferedReader using the InputStreamReader created.
		 BufferedReader stdin = new BufferedReader( isr );

		 // 3. Don't forget to prompt the user
		 System.out.print( "Given number: " );

		 // 4. Use the BufferedReader to read a line of text from the user.
		 String input = stdin.readLine();

		 // 5. Now, you can do anything with the input string that you need to.
		 // Like, output it to the user.
		 int given_number=Integer.parseInt(input);

		int sum=0;

		while(given_number>0)
		{
			int remainder=given_number%10;
			sum+=remainder;
			given_number/=10;
		}

		System.out.println("Output:"+sum);
	}
}