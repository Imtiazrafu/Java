

//178 Java 2
//StaticByName
//Static method

class StaticDemo {

      static int a = 42;
      static int b = 99;

      static void callme()
             {
             System.out.println("a = " + a);
             }
}

class Static4{
      public static void main(String args[]) {

      //StaticDemo.callme();
      System.out.println("b = " + StaticDemo.b);
      StaticDemo.callme();

      }
}