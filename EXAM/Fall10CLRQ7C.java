

abstract class Figure {
	     double dim1;
	     double dim2;

         Figure(double x,double y) {
      	        dim1=x;
    	        dim2=y;
         }

        abstract double calculatearea();
}


class Rectangle extends Figure{

      Rectangle(double x,double y) {
    	       super(x,y);
              }
      double calculatearea(){
    	     return dim1*dim2;
             }
}


class Triangle extends Figure{

      Triangle(double x,double y) {
    	      super(x,y);
              }
     double calculatearea(){
    	    return (dim1*dim2)/2;
            }
}



public class Fall10CLRQ7C {
public static void main(String args[]){

	   Rectangle ob=new Rectangle(2,3);
	   Triangle ob1=new Triangle(4,5);

       Figure ref;
             ref=ob;
             double area=ref.calculatearea();

             ref=ob1;
             double area2=ref.calculatearea();

       System.out.println("area of Rectangle="+area);
       System.out.println("area of Triangle="+area2);


	}
}