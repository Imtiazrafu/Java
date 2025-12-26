
class box
 	     {

         public double width;
         public double height;
         public double depth;

         }


class mainclass1a
       {

       public static void main(String args[])

    	      {

              box mybox=new box();

              mybox.width=10;
              mybox.height=20;
              mybox.depth=30;

              double vol=(mybox.width*mybox.height*mybox.depth);
              System.out.println("volume:"+vol);

              }

		}

