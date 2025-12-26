//Adding a Method to the Box Class
//HBR139
// This program includes a method inside the box class.

class Box
      {

      double width;
      double height;
      double depth;


      void volume()    // volume is a metod which is  computing and displaying volume of a box
          {
          double vol;
          vol=width * height * depth;
          System.out.println("Volume is:"+vol);
          }
      }


class BoxDemo3a{

         public static void main(String args[]) {

         Box mybox1 = new Box();
         Box mybox2 = new Box();

         mybox1.width = 10;  // assign values to mybox1's instance variables
         mybox1.height = 20;
         mybox1.depth = 15;


         mybox2.width = 3;    /* assign different values to mybox2's instance variables */
         mybox2.height = 6;
         mybox2.depth = 9;

         mybox1.volume();    // display volume of first box

         mybox2.volume();    // display volume of second box
       }
}