
class Figure{
      private int width;
      private int height;

      Figure(int x,int y)
            {
            width=x;
	        height=y;
            }
     void display(){
           System.out.println(width);
           System.out.println(height);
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
	  double area;
	  int depth;
      Triangle (int p,int q,int r)
            {
            super(p,q);
	        depth=r;
            }


      void area()
           {
	       area=0.5* super.t() * super.m();
           }

      void display()
           {
	       super.display();
       	   System.out.println(area);
           }
}


class Labwork7c{
	  public static void main(String args[]){

      Triangle ob=new Triangle(4,5,1);
         	   ob.area();
		       ob.display();
	 }
}

