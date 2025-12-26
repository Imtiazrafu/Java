

//Returning a Value
//143 J a v a ™ 2
// Now, volume() returns the volume of a box.


class Box {
          double width;
          double height;
          double depth;


          double volume()   //  volume is a metod which is computing volume and returning volume
                 {
                 return width * height * depth;
                 }
           }


class BoxDemo4{
      public static void main(String args[]) {

      Box mybox1 = new Box();
      Box mybox2 = new Box();

      double vol;

      mybox1.width = 10;  // assign values to mybox1's instance variables
      mybox1.height = 20;
      mybox1.depth = 15;

      mybox2.width = 3;   /* assign different values to mybox2's instance variables */
      mybox2.height = 6;
      mybox2.depth = 9;


      vol = mybox1.volume();   // get volume of first box
      System.out.println("Volume is " + vol);

      vol = mybox2.volume();  // get volume of second box
      System.out.println("Volume is " + vol);
     }
}