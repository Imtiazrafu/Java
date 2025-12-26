

//Parameterized Constructors
//148 J a v a ™ 2
/* Here, Box uses a parameterized constructor to initialize the dimensions of a box.*/

class Box {
          double width;
          double height;
          double depth;

          Box(double w, double h, double d)   // This is the constructor for Box.
             {
             width = w;
             height = h;
             depth = d;
             }

         double volume() // compute and return volume
	            {
	            return width * height * depth;
                }
}

class BoxDemo7 {
      public static void main(String args[]) {

      Box mybox1 = new Box(10, 20, 15); // declare, allocate, and initialize Box objects
      Box mybox2 = new Box(3, 6, 9);

      double vol;

      vol = mybox1.volume();  // get volume of first box
      System.out.println("Volume is " + vol);


      vol = mybox2.volume();  // get volume of second box
      System.out.println("Volume is " + vol);
      }
}
