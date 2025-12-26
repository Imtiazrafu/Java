

class Box{
      private int width;
      private int height;
      private int depth;

      Box(int a,int b, int c)
         {
      	 width=a;
	     height=b;
	     depth=c;
	     }

     Box(Box ob)
         {
         width=ob.width;
         height=ob.height;
         depth=ob.depth;
         }

     void print(){
 	      System.out.println("Box width="+width);
 	      System.out.println("Box height="+height);
 	      System.out.println("Box depth="+depth);
 	      }

    int w(){
	    return width;
	    }

    int h(){
	    return height;
	    }

    int d(){
	    return depth;
	    }

}

class Boxweight extends Box{

	 int weight;

     Boxweight(Boxweight ob)
              {
	          super(ob);
	          weight=ob.weight;
	          }

     Boxweight(int d,int e,int f,int g)
              {
           	  super(d,e,f);
	          weight=g;
	          }

     void print(){
	      super.print();
	      System.out.println("Box weight="+weight);
          }

}

class Shipment extends Boxweight{

	  double cost;
	  double volume;

      Shipment(Shipment ob)
              {
	          super(ob);
              cost=ob.cost;
              }

     Shipment(int h,int i,int j,int k,double l)
             {
	         super(h,i,j,k);
	         cost=l;
             }

     void volume(){
	      int m,n,o;
	      m=super.w();
	      n=super.h();
	      o=super.d();
	      volume=m*n*o;
          }

     void print(){
	      super.print();
	      System.out.println("Box volume="+volume);
	      System.out.println("Box cost="+cost);
          }
}


class Mainclass1{

public static void main(String args[]){


Shipment ship=new Shipment(10,20,5,30,3.4);

    ship.volume();
	ship.print();

	}
	}




