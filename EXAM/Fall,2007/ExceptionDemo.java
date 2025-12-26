class MyException1 extends Exception
{
	private int first_number;

	MyException1(int f)
	{
		first_number=f;
	}

	public String toString()
	{
		return "The first number is out of range";
	}
}

class MyException2 extends Exception
{
	private int second_number;

	MyException2(int s)
	{
		second_number=s;
	}

	public String toString()
	{
		return "The second number is out range";
	}
}

class ExceptionDemo
{
	public static void main(String args[])
	{
		int first_num=Integer.parseInt(args[0]);
	 	int second_num=Integer.parseInt(args[1]);

		try
		{
			if(first_num<30||first_num>40)
			{
				throw new MyException1(first_num);
			}
			else if(second_num<50||second_num>60)
			{
				throw new MyException2(second_num);
			}
			System.out.println(first_num*second_num);
		}
		catch(MyException1 e)
		{
			System.out.println(e);
		}
		catch(MyException2 e)
		{
			System.out.println(e);
		}
	}
}