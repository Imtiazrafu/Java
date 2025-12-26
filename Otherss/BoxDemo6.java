

//Constructors
//145J a v a ™ 2
/* Here, Box uses a constructor to initialize the dimensions of a box.*/

class Box {
          double width;
          double height;
          double depth;


          Box() // This is the constructor for Box.
             {
             System.out.println("Constructing Box");
             width = 10;
             height = 10;
             depth = 10;
             }

           double volume() // compute and return volume
                 {
                 return width * height * depth;
                 }
          }


class BoxDemo6 {
      public static void main(String args[]) {

      // declare, allocate, and initialize Box objects
      Box mybox1 = new Box();
      Box mybox2 = new Box();

      double vol;

      vol = mybox1.volume();  // get volume of first box
      System.out.println("Volume is " + vol);

      vol = mybox2.volume();  // get volume of second box
      System.out.println("Volume is " + vol);
      }
}