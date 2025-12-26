import java.io.*;

class OddEven
{
	static void display(String input)
	{
		if(Integer.parseInt(input)%2==0)
		{
			System.out.println("EVEN");
		}
		else
		{
			System.out.println("ODD");
		}
	}

	public static void main(String args[])throws IOException
	{
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader stdin=new BufferedReader(isr);
		System.out.print("Give an integer: ");
		String input=stdin.readLine();
		display(input);
	}
}