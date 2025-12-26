

import java.io.*;
class Time{

      int hour;
      int min;
      int sec;

      void overload()
           {
           hour=3;
           min=5;
           sec=44;
           display();
           }

      void overload(int x,int y, int z)
           {
           hour=x;
           min=y;
           sec=z;
           display();
           }

      void overload(Time ob1)
           {
           hour=ob1.hour;
           min=ob1.min;
           sec=ob1.sec;
           display();
           }

      void display()
           {
		   System.out.println("hour,min,sec="+ hour+":" +min+":" +sec);
           }

}

class OverloadMethod5c{
      public static void main(String args[]){

      Time ob1=new Time();

           ob1.overload();
           ob1.overload (5,10,15);

      Time ob2=new Time();
           ob2.overload (ob1);

      }
 }

