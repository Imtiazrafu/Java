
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


          void volume() // volume is a metod which is  computing and displaying volume of a box
	 	     {
	 	     double vol;
	 	     vol=width * height * depth;
	 	     System.out.println("Volume is:"+vol);
	 	     }


}

class BoxDemo7a {
      public static void main(String args[]) {

      Box mybox1 = new Box(10, 20, 15); // declare, allocate, and initialize Box objects
      Box mybox2 = new Box(3, 6, 9);


      mybox1.volume();  // display volume of first box

      mybox2.volume();  // display volume of first box

      }
}
