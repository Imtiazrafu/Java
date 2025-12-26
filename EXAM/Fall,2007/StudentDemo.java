class Student
{
	private String name;
	private String roll;
	private double GPA;

	Student(String n,String r,double g)
	{
		name=n;
		roll=r;
		GPA=g;
	}

	void setName(String nam)
	{
		name=nam;
	}
	String getName()
	{
		return name;
	}

	void setRoll(String rl)
	{
		roll=rl;
	}
	String getRoll()
	{
		return roll;
	}

	void setGPA(double gp)
	{
		GPA=gp;
	}
	double getGPA()
	{
		return GPA;
	}
}

class StudentDemo
{
	public static void main(String args[])
	{
		Student std1=new Student("X","Y",3.687);

		std1.setName("X");
		std1.setRoll("Y");
		std1.setGPA(3.687);

		System.out.println(std1.getName());
		System.out.println(std1.getRoll());
		System.out.println(std1.getGPA());
	}
}