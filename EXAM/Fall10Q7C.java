


abstract class Vehicle {
	     double speed;
	     double price;
	     double runhourpermonth;

         Vehicle(double x,double y,double z) {
     	        speed=x;
     	        price=y;
           	    runhourpermonth=z;
                }
}


interface Cost{
	      double calculatecostpermonth();
}


class Bus extends Vehicle implements Cost {

	  double expenseperhour;

      Bus(double x,double y,double z,double b) {
    	   super(x,y,z);
    	   expenseperhour=b;
           }

      public double calculatecostpermonth(){
    	   return 30*runhourpermonth * expenseperhour;
           }
}


class Car extends Vehicle implements Cost {

      Car(double x,double y,double z) {
         super(x,y,z);
         }

      public double calculatecostpermonth()
             {

    	     if(runhourpermonth>10000)
    		    return (price*5)/100;
    	     else
    		    return (price*5)/100;
             }
}


public class Fall10Q7C {
	public static void main(String args[]){
		Bus ob=new Bus(2,3,4,5);
		Car ob1=new Car(5,6,7);

		Cost ref;
		ref=ob;
		double ans=ref.calculatecostpermonth();

		ref=ob1;
		double ans1=ref.calculatecostpermonth();
		System.out.println("ans="+ans);
		System.out.println("ans1="+ans1);

	}


}