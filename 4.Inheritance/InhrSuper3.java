

//199 J a v a ™ 2 :
// A complete implementation of BoxWeight.

class Box {
      private double width;
      private double height;
      private double depth;

      Box(Box ob) {// construct clone of an object
         width = ob.width;// pass object to constructor
         height = ob.height;
         depth = ob.depth;
         }

      Box(double w, double h, double d) {// constructor used when all dimensions specified
         width = w;
         height = h;
         depth = d;
         }

      Box() {// constructor used when no dimensions specified
         width = -1; // use -1 to indicate
         height = -1; // an uninitialized
         depth = -1; // box
         }

      Box(double len) {// constructor used when cube is created
         width = height = depth = len;
         }

      double volume(){// compute and return volume
             return width * height * depth;
             }
}


class BoxWeight extends Box{// BoxWeight now fully implements all constructors.
      double weight; // weight of box

      BoxWeight(BoxWeight ob) {// construct clone of an object
         super(ob); // pass object to constructor
         weight = ob.weight;
         }

      BoxWeight(double w, double h, double d, double m) {// constructor when all parameters are specified
         super(w, h, d); // call superclass constructor
         weight = m;
         }

      BoxWeight() {// default constructor
         super();
         weight = -1;
         }

     BoxWeight(double len, double m) { // constructor used when cube is created
         super(len);
         weight = m;
         }
}

class InhrSuper3{
public static void main(String args[]) {
       BoxWeight mybox1 = new BoxWeight(10, 20, 15, 34.3);
       BoxWeight mybox2 = new BoxWeight(2, 3, 4, 0.076);
       BoxWeight mybox3 = new BoxWeight(); // default
       BoxWeight mycube = new BoxWeight(3, 2);
       BoxWeight myclone = new BoxWeight(mybox1);

       double vol;
       vol = mybox1.volume();
       System.out.println("Volume of mybox1 is " + vol);
       System.out.println("Weight of mybox1 is " + mybox1.weight);
       System.out.println();

       vol = mybox2.volume();
       System.out.println("Volume of mybox2 is " + vol);
       System.out.println("Weight of mybox2 is " + mybox2.weight);
       System.out.println();

       vol = mybox3.volume();
       System.out.println("Volume of mybox3 is " + vol);
       System.out.println("Weight of mybox3 is " + mybox3.weight);
       System.out.println();

       vol = myclone.volume();
       System.out.println("Volume of myclone is " + vol);
       System.out.println("Weight of myclone is " + myclone.weight);
       System.out.println();

       vol = mycube.volume();
       System.out.println("Volume of mycube is " + vol);
       System.out.println("Weight of mycube is " + mycube.weight);
       System.out.println();
       }
}