

class Figure{
      private int width;
      private int height;

      Figure()
            {
            width=4;
	        height=2;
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

      void area()
           {
	       area=0.5*super.t()*super.m();
           }

      void display()
           {
	       super.display();
       	   System.out.println(area);
           }
}


class Labwork7 {
	  public static void main(String args[]){

      Triangle ob=new Triangle();
         	   ob.area();
		       ob.display();
	 }
}

