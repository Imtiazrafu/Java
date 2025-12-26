

import java.io.*;
class Time{
      int hour;
      int min;
      int sec;

      Time()
          {
          hour=3;
          min=5;
          sec=44;
          }

      Time(int x,int y, int z)
          {
          hour=x;
          min=y;
          sec=z;
          }

      Time(Time ob1)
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


class OverloadConstructor3A{
      public static void main(String args[]){

      Time ob1=new Time();

           ob1.display();

      Time ob2=new Time(5,10,15);

           ob2.display();

      Time ob3=new Time(ob1);
           ob3.display();

      }
 }


