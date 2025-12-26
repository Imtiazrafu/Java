

//193 J a v a ™ 2 :
// This program uses inheritance to extend Box.

class Box{
      double width;
      double height;
      double depth;

      Box(Box ob){// construct clone of an object
         width = ob.width;// pass object to constructor
         height = ob.height;
         depth = ob.depth;
         }

      Box(double w, double h, double d){// constructor used when all dimensions specified
         width = w;
         height = h;
         depth = d;
         }

      Box(){// constructor used when no dimensions specified
         width = -1; // use -1 to indicate
         height = -1; // an uninitialized
         depth = -1; // box
         }

      Box(double len){// constructor used when cube is created
         width = height = depth = len;
         }

      double volume(){// compute and return volume
             return width * height * depth;
             }
}

class BoxWeight extends Box{//Here, Box is extended to include weight.
      double weight; // weight of box

      BoxWeight(double w, double h, double d, double m){// constructor for BoxWeight
               width = w;
               height = h;
               depth = d;
               weight = m;
               }
}

class  Inheritance5{
public static void main(String args[]){
       BoxWeight mybox1 = new BoxWeight(10, 20, 15, 34.3);
       BoxWeight mybox2 = new BoxWeight(2, 3, 4, 0.076);

       double vol;
       vol = mybox1.volume();
       System.out.println("Volume of mybox1 is " + vol);
       System.out.println("Weight of mybox1 is " + mybox1.weight);
       System.out.println();

       vol = mybox2.volume();
       System.out.println("Volume of mybox2 is " + vol);
       System.out.println("Weight of mybox2 is " + mybox2.weight);
       }
}