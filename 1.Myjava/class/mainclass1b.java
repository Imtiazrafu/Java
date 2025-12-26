
 class box
 	     {

         private double width;
         private double height;
         private double depth;

         void set_value (double w,double h,double d )
              {

			  width=w;
			  height=h;
			  depth=d;

		      }


		 double volume()
		      {

              double vol;
              vol=width*height*depth;
              return vol;

    		  }
		 }


class mainclass1b
      {

      public static void main(String args[])

    	      {

              box mybox=new box();


              mybox.set_value (10,20,30);

              double vol=mybox.volume();
              System.out.println("volume:"+vol);

              }
	   }

