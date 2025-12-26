

//class work
//Static method

class test{

      static int x= 1;//must be static for  static method
      static int y= 2;//must be static  for  static method


       static  void incr(){//static method
           x++;
           y++;
           }

}

class Static3{
      public static void main(String args[]) {

      test ob1=new test();
      test ob2=new test();

           //test.incr();

      System.out.println("x:"+ob1.x +"  y:"+ob1.y);

      System.out.println("x:"+ob2.x+"  y:"+ob2.y);


            ob1.incr();
      System.out.println("x:"+ob1.x +"  y:"+ob1.y);

           ob2.incr();

      System.out.println("x:"+ob2.x+"  y:"+ob2.y);


     }

}