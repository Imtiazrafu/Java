class Reet
{
	double length;
	double width;

	Reet(double l,double w)
	{
		length=l;
		width=w;
	}

	Reet()
	{
		length=0.0;
		width=0.0;
	}

	Reet(double len)
	{
		length=width=len;
	}
}

class ReetDemo
{
	public static void main(String args[])
	{
		Reet ob1=new Reet(2.0,3.0);
		Reet ob2=new Reet();
		Reet ob3=new Reet(5.0);
	}
}