

//class work
//Static variable

class test {

      int x= 1;
      static int y= 2;

}

class Static1{
      public static void main(String args[]) {

      int a=3;

      test ob=new test();

      System.out.println("x:"+ob.x);

      System.out.println("y:"+test.y);

      System.out.println("a:"+a);

     }

}