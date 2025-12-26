abstract class Figure
{
	double dim1;
	double dim2;
	Figure(double d1,double d2)
	{
		dim1=d1;
		dim2=d2;
	}

}

interface Area
{
	double calculateArea();
}

class Rectangl extends Figure implements Area
{
	Rectangl(double d1,double d2)
	{
		super(d1,d2);
	}

	public double calculateArea()
	{
		return dim1*dim2;
	}
}

class Triangle extends Figure implements Area
{
	Triangle(double d1,double d2)
	{
		super(d1,d2);
	}

	public double calculateArea()
	{
		return dim1*dim2/2;
	}
}

class FigureDemo
{
	public static void main(String args[])
	{
		Rectangl rec=new Rectangl(2.0,3.0);
		Triangle tri=new Triangle(6.0,3.0);

		System.out.println("Dimension of Rectangle: "+rec.calculateArea());
		System.out.println("Dimension of Triangle: "+tri.calculateArea());
	}
}