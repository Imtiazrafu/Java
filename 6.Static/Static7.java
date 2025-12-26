

//StaticNastedClass
class Outer{
      static int outer_x=100;

      static void  test(){
    	     Inner ob=new Inner();
    	           ob.display();
    	     System.out.println(ob.inner_y);
             }

      static class Inner {
	     static int inner_y=50;
	     static void display(){
		    System.out.println(outer_x);
                    }
	     }
}


class Static7{
public static void main(String args[]){
       //Inner ob=new Inner();
       Outer ob1=new Outer();
	     ob1.test();

       }
}