

//161 J a v a ™ 2 :
//Overloading Constructors
/* Here, Box defines three constructors to initialize the dimensions of a box various ways.*/

class Box {
      double width;
      double height;
      double depth;


       Box(double w, double h, double d) // constructor used when all dimensions specified
          {
          width = w;
          height = h;
          depth = d;
          }

       Box() // constructor used when no dimensions specified
          {
          width = -1; // use -1 to indicate
          height = -1; // an uninitialized
          depth = -1; // box
          }

       Box(double len) // constructor used when cube is created
          {
          width = height = depth = len;
          }

       double volume() // compute and return volume
              {
              return width * height * depth;
              }
}


class OverloadConstructor2A {
      public static void main(String args[]) {


      Box mybox1 = new Box(10, 20, 15);  // create boxes using the various constructors
      Box mybox2 = new Box();
      Box mycube = new Box(7);
      double vol;

      vol = mybox1.volume();  // get volume of first box
      System.out.println("Volume of mybox1 is " + vol);

      vol = mybox2.volume();  // get volume of second box
      System.out.println("Volume of mybox2 is " + vol);

      vol = mycube.volume();  // get volume of cube
      System.out.println("Volume of mycube is " + vol);
      }
}