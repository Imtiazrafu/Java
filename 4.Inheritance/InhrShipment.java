

//204 J a v a ™ 2 :
//use ofshipment
// Extend BoxWeight to include shipping costs.
// Start with Box.

class Box {
      private double width;
      private double height;
      private double depth;


      Box(Box ob) {  // construct clone of an object
         width = ob.width; // pass object to constructor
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

      Box(double len){ // constructor used when cube is created
         width = height = depth = len;
         }

      double volume(){// compute and return volume
         return width * height * depth;
         }
}


class BoxWeight extends Box {// Add weight.
      double weight; // weight of box


      BoxWeight(BoxWeight ob) { // construct clone of an object
         super(ob);// pass object to constructor
         weight = ob.weight;
         }

      BoxWeight(double w, double h, double d, double m){/*constructor when all
         parameters are specified*/
         super(w, h, d); // call superclass constructor
         weight = m;
         }

      BoxWeight() {// default constructor
         super();
         weight = -1;
         }

      BoxWeight(double len, double m) {// constructor used when cube is created
         super(len);
         weight = m;
         }
}

class Shipment extends BoxWeight {// Add shipping costs
      double cost;

      Shipment(Shipment ob) { // construct clone of an object
         super(ob);// pass object to constructor
         cost = ob.cost;
         }

      Shipment(double w, double h, double d,double m, double c) {/* constructor when all
         parameters are specified*/
         super(w, h, d, m); // call superclass constructor
         cost = c;
         }

      Shipment() {// default constructor
         super();
         cost = -1;
         }

     Shipment(double len, double m, double c) {// constructor used when cube is created
        super(len, m);
        cost = c;
        }
}

class InhrShipment {
      public static void main(String args[]) {

      Shipment shipment1 =new Shipment(10, 20, 15, 10, 3.41);
      Shipment shipment2 =new Shipment(2, 3, 4, 0.76, 1.28);

      double vol;
      vol = shipment1.volume();
      System.out.println("Volume of shipment1 is " + vol);
      System.out.println("Weight of shipment1 is "+ shipment1.weight);
      System.out.println("Shipping cost: $" + shipment1.cost);
      System.out.println();

      vol = shipment2.volume();
      System.out.println("Volume of shipment2 is " + vol);
      System.out.println("Weight of shipment2 is "+ shipment2.weight);
      System.out.println("Shipping cost: $" + shipment2.cost);
      }
}