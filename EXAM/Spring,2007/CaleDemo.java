class Cale
{
	int a;
	int b;

	int add(int a,int b)
	{
		return a+b;
	}
	double add(double x,double y)
	{
		return x+y;
	}

	int sub(int a,int b)
	{
		return a-b;
	}
	double sub(double x,double y)
	{
		return x-y;
	}

	double div(int a,int b)
	{
		return a/b;
	}
	double div(double x,double y)
	{
		return x/y;
	}

	int mul(int a,int b)
	{
		return a*b;
	}
	double mul(double x,double y)
	{
		return x*y;
	}
}

class CaleDemo
{
	public static void main(String args[])
	{
		Cale ob=new Cale();

		System.out.println(ob.add(2,3));
		System.out.println(ob.add(2.1,3.1));
		System.out.println(ob.sub(5,2));
		System.out.println(ob.sub(3.5,2.7));
		System.out.println(ob.div(6,3));
		System.out.println(ob.div(10.0,2.7));
		System.out.println(ob.mul(2,3));
		System.out.println(ob.mul(3.0,0.5));
	}
}