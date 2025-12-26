abstract class Vehicle
{
	double speed;
	double price;
	double runHourPerMonth;

	Vehicle(double s,double p,double r)
	{
		speed=s;
		price=p;
		runHourPerMonth=r;
	}

	abstract double calculateCostPerMonth();
}

class Bicycle extends Vehicle
{
	double expensePerHour;

	Bicycle(double s,double p,double r,double expense)
	{
		super(s,p,r);
		expensePerHour=expense;
	}

	double calculateCostPerMonth()
	{
		return 30*runHourPerMonth*expensePerHour;
	}
}

class Car extends Vehicle
{

	Car(double s,double p,double r)
	{
		super(s,p,r);
	}

	double calculateCostPerMonth()
	{
		if(runHourPerMonth>10000)
		{
			return price*10/100;
		}
		else
		{
			return price*5/100;
		}

	}
}

class VehicleDemo
{
	public static void main(String args[])
	{
		Bicycle bicycle=new Bicycle(20.0,3000.0,5.0,20.0);
		Car car=new Car(80.0,500000.0,300.0);

		System.out.println("Biclycle:\nSpeed: "+bicycle.speed+"km/hr");
		System.out.println("Price: "+bicycle.price+"taka");
		System.out.println("Run hour/month: "+bicycle.runHourPerMonth+"hour");
		System.out.println("Run expense/hour: "+bicycle.expensePerHour+"taka");
		System.out.println("Monthly cost: "+bicycle.calculateCostPerMonth()+"taka");

		System.out.println();

		System.out.println("Car:\nSpeed: "+car.speed+"km/hr");
		System.out.println("Price: "+car.price+"taka");
		System.out.println("Run hour/month: "+car.runHourPerMonth+"hour");
		System.out.println("Monthly cost: "+car.calculateCostPerMonth()+"taka");

	}
}