

abstract class Figure{
         private int width;
         private int height;

         Figure(int x,int y)
               {
               width=x;
	           height=y;
	           }

        abstract void display()
                 {
                 System.out.println(width+heigth);
                 }
}

class Triangle extends Figure{

	  Triangle(int x,int y){

		  super display(x,y);
          }

      void area(){
           float area;
	       area=0.5*width*height;
           }

    void display(){
	     super.display();
   	     System.out.println(area);
     }
}



class  Labwork7b {

	public static void main(String args[]){

		Triangle ob=new Triangle(4,2);

		ob.area();
	}
}

