class Box
 	     {

             double hight;
             double width;
             double depth;

             }


class  Mainclass3c
       {

       public static void main(String args[])

    	      {

               Box box1=new Box();

               box1.hight=11;
               box1.width=20;
               box1.depth=25;

             double vol1=box1.hight*box1.width*box1.depth;

             System.out.println("hight:"+ box1.hight);
             System.out.println("width:"+ box1.width);
             System.out.println("depth:"+ box1.depth);

             System.out.println("volume:" +vol1);
             System.out.println();

			    Box box2=new Box();

			    box2.hight=6;
			    box2.width=8;
			    box2.depth=7;

			  double vol2=box2.hight*box2.width*box2.depth;

			  System.out.println("hight:"+ box2.hight);
			  System.out.println("width:"+ box2.width);
			  System.out.println("depth:"+ box2.depth);

              System.out.println("volume:" +vol2);
              }


	}
