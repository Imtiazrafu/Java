import java.io.*;


class Determine
{
	public static void main(String args[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader( System.in );

		BufferedReader stdin = new BufferedReader( isr );


		System.out.print( "Type 10 numbers: ");
		int neg=0;
		int pos=0;
		int zero=0;
		for(int i=0;i<10;i++)
		{
			String input = stdin.readLine();
			if(Integer.parseInt(input)<0)
			{
				neg++;
			}
			if(Integer.parseInt(input)>0)
			{
				pos++;
			}
			if(Integer.parseInt(input)==0)
			{
				zero++;
			}
		}

		System.out.println("Number of Negative numbers: "+neg);
		System.out.println("Number of Positive numbers: "+pos);
		System.out.println("Number of zeros:"+zero);
	}
}