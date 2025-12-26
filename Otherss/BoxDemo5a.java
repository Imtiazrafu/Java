//Adding a Method That Takes Parameters
//144 J a v a ™ 2
// This program uses a parameterized method.
class Box {
          double width;
          double height;
          double depth;

          void setDim(double w, double h, double d)  //a parameterized method. setting dimensions of box
                 {
                 width = w;
                 height = h;
                 depth = d;
                 }


          void volume()    // volume is a metod which is  computing and displaying volume of a box
	            {
	            double vol;
	            vol=width * height * depth;
	            System.out.println("Volume is:"+vol);
	            }

           }

class BoxDemo5a {
      public static void main(String args[]){

      Box mybox1 = new Box();
      Box mybox2 = new Box();


      mybox1.setDim(10, 20, 15); // initialize each box
      mybox2.setDim(3, 6, 9);


      mybox1.volume(); // display volume of first box

      mybox2.volume();  // display volume of second box

     }
}