
class area
 	     {
         void print(int x)
                   {
				   System.out.println("Area of square :"+ (x*x));
			       }


         void print(int x,int y)
	               {
	               System.out.println("Area of triangle :"+ (0.5*x*x));
	               }

          }



class mainclass2

        {
        public static void main(String args[])

    	      {
              area ob1=new area();

              ob1.print(5);
              ob1.print(5,10);

              }

         }

