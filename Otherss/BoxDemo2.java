

//declares two Box objects.
//134 J a v a ™ 2
// This program declares two Box objects.

class Box
      {
      double width;  //nstance variables
      double height;
      double depth;
      }

class BoxDemo2

{
        public static void main(String args[]) {


        Box mybox1 = new Box(); //mybox1 is an object
        Box mybox2 = new Box(); //mybox2 is an object

        double vol;

        mybox1.width = 10;  // assign values to mybox1's instance variables
        mybox1.height = 20;
        mybox1.depth = 15;



        mybox2.width = 3;   // assign values to mybox2's instance variables
        mybox2.height = 6;
        mybox2.depth = 9;

        vol = mybox1.width * mybox1.height * mybox1.depth;  // compute volume of first box
        System.out.println("Volume is " + vol);

        vol = mybox2.width * mybox2.height * mybox2.depth;// compute volume of second box
        System.out.println("Volume is " + vol);
        }
}