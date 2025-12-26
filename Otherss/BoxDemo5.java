

//Adding a Method That Takes Parameters
//144 J a v a ™ 2
// This program uses a parameterized method.
class Box {
          double width;
          double height;
          double depth;

          double volume()  // volume is a metod which is computing volume and returning volume
                 {
                 return width * height * depth;
                 }

          void setDim(double w, double h, double d)  //a parameterized method. setting dimensions of box
                 {
                 width = w;
                 height = h;
                 depth = d;
                 }
          }


class BoxDemo5 {
      public static void main(String args[]){

      Box mybox1 = new Box();
      Box mybox2 = new Box();

      double vol;
      mybox1.setDim(10, 20, 15); // initialize each box
      mybox2.setDim(3, 6, 9);


      vol = mybox1.volume(); // get volume of first box
      System.out.println("Volume is " + vol);

     vol = mybox2.volume();  // get volume of second box
     System.out.println("Volume is " + vol);
     }
}