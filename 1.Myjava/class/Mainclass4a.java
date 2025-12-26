class Box
 	     {

             double hight;
             double width;
             double depth;

             void set_value (double h,double w,double d)
                  {
                  hight=h
                  width=w
                  depth=d
                  }




		 }


class  Mainclass4a
       {

       public static void main(String args[])

    	      {

              Box box1=new Box;
              box1.set_value(2,3,4)


              double vol1=box1.hight*box1.width*box1.depth;

             System.out.println("hight:"+ box1.hight);
             System.out.println("width:"+ box1.width);
             System.out.println("depth:"+ box1.depth);

             System.out.println("volume:" +vol1);
		  }
	 }