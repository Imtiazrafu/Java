

//class work
//Static variable

class test{

      int x= 1;
      static int y= 2;


      void incr(){
           x++;
           y++;
           }

}

class Static2{
      public static void main(String args[]) {

      test ob1=new test();
      test ob2=new test();



      System.out.println("x:"+ob1.x +"  y:"+ob1.y);

      System.out.println("x:"+ob2.x+"  y:"+ob2.y);


            ob1.incr();
      System.out.println("x:"+ob1.x +"  y:"+ob1.y);

           ob2.incr();

      System.out.println("x:"+ob2.x+"  y:"+ob2.y);


     }

}