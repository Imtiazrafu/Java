class Shape
{
	public double length;
	public double width;
	public double height;

	void setLenght(double len)
	{
		length=len;
	}
	double getLength()
	{
		return length;
	}

	void setWidth(double w)
	{
		width=w;
	}
	double getWidth()
	{
		return width;
	}

	void setHeight(double h)
	{
		height=h;
	}
	double getHeight()
	{
		return height;
	}
}

class Cube extends Shape
{
	private double left;
	private double top;

	Cube(double len,double wid,double ht,double lef,double tp)
	{
		length=len;
		width=wid;
		height=ht;
		left=lef;
		top=tp;
	}

	void display()
	{
		System.out.println(length);
		System.out.println(width);
		System.out.println(height);
		System.out.println(left);
		System.out.println(top);
	}
}

class ShapeDemo
{
	public static void main(String args[])
	{
		Cube ob=new Cube(4.0,3.0,2.0,5.0,6.0);

		ob.display();
	}
}