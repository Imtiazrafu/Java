

import java .text.DecimalFormat;
class Time{
      int hour;
      int min;
      int sec;

      Time()
          {
          hour=3;
          min=5;
          sec=44;
          display();
          }

      Time(int x,int y, int z)
          {
          hour=x;
          min=y;
          sec=z;
          display();
          }


      Time(Time ob1)
          {
	  hour=ob1.hour;
          min=ob1.min;
          sec=ob1.sec;
          }

      void display()
           {
           if (hour>12)
              {
	      DecimalFormat ob= new DecimalFormat("00");

			   ob.format(hour);
			   ob.format(min);
			   ob.format(sec);

	       System.out.println(ob.format(hour%12)+":"+ ob.format(min) +":" +ob.format(sec));
               }

           else{
	       DecimalFormat ob= new DecimalFormat("00");
			     ob.format(hour);
			     ob.format(min);
			     ob.format(sec);

	       System.out.println(ob.format(hour%12)+":"+ ob.format(min) +":" +ob.format(sec));
               }
            }

}

class OverloadConstructor3D{
      public static void main(String args[]){

      Time ob1=new Time();

      Time ob2=new Time(15,10,15);

      Time ob3=new Time(ob1);

      }
 }


