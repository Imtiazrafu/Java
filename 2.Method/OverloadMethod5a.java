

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
           }

      void overload(int x,int y, int z)
           {
           hour=x;
           min=y;
           sec=z;
           }

      void overload(Time ob1)
           {
           hour=ob1.hour;
           min=ob1.min;
           sec=ob1.sec;
           }

      void display()
           {
		   System.out.println("hour,min,sec="+ hour+":" +min+":" +sec);
           }

}

class OverloadMethod5a{
      public static void main(String args[]){

      Time ob1=new Time();

           ob1.overload();
           ob1.display();

           ob1.overload (5,10,15);
           ob1.display();

      Time ob2=new Time();

           ob2.overload (ob1);
           ob2.display();

      }
 }



