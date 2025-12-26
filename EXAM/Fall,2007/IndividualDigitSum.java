class IndividualDigitSum
{
	public static void main(String args[])
	{
		int given_number=Integer.parseInt(args[0]);
		int sum=0;

		while(given_number>0)
		{
			int remainder=given_number%10;
			sum+=remainder;
			given_number/=10;
		}

		System.out.println("Summation of indivigual digit is:"+sum);
	}
}