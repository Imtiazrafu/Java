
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


        void volume() // volume is a metod which is  computing and displaying volume of a box
	           {
	           double vol;
	           vol=width * height * depth;
	           System.out.println("Volume is:"+vol);
	           }

          }


class BoxDemo6a {
      public static void main(String args[]) {

      // declare, allocate, and initialize Box objects
      Box mybox1 = new Box();
      Box mybox2 = new Box();


      mybox1.volume();  // display volume of first box

      mybox2.volume();  //display volume of second box


      }
}