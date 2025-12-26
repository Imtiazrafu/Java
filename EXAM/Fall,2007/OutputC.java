class OutputC
{
	public static void main(String arge[])
	{
		try
		{
			int a=5;
			System.out.println("output: "+a);
		}
		catch(ArrayIndexOutOfBoundsException e)
					{
						System.out.println("ArrayIndexOutOfBoundsException caught");
			}
		catch(IndexOutOfBoundsException e)
			{
				System.out.println("IndexOutOfBoundsException cught");
			}

	}
}