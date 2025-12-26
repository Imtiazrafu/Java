

//Declaring Objects
//132 J a v a ™ 2
/* A program that uses the Box class. Call this file BoxDemo.java */

class Box
      {
      double width; //instance variables
      double height;
      double depth;
      }




class BoxDemo     // main class named BoxDemo
        {
        public static void main(String args[])
              {
              Box mybox = new Box(); //mybox is an object

              double vol;

              mybox.width = 10;   // assign values to mybox's instance variables
              mybox.height = 20;
              mybox.depth = 15;

              vol = mybox.width * mybox.height * mybox.depth;  // compute volume of box
              System.out.println("Volume is " + vol);
             }
        }