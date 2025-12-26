class Figure{
      private int width;
      private int height;

      Figure(int x,int y)
            {
            width=x;
	        height=y;
            }

      int t()
           {
           return width;
           }

      int m()
           {
           return height;
           }

}

class Triangle extends Figure{
	  double ar;
	  int depth;

      Triangle (int p,int q,int r)
               {
               super(p,q);
	           depth=r;
               }

      double area()
             {
	         return ar=0.5* super.t() * super.m();
             }
}


class Labwork7d{
	  public static void main(String args[]){

      Triangle ob=new Triangle(4,5,1);

               System.out.println(ob.t());
               System.out.println(ob.m());
               System.out.println(ob.depth);

               System.out.println(ob.area());
	 }
}

