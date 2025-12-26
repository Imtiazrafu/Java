

// Demonstrate an inner class.
//182 J a v a ™ 2

class Outer{
      int outer_x = 100;

      void test() {
           Inner inner = new Inner();
           inner.display();
           }

      class Inner {// this is an inner class
            void display(){
                 System.out.println("display: outer_x = " + outer_x);
                 }
           }
}

class InnerClassDemo {
      public static void main(String args[]) {
      Outer outer = new Outer();
      outer.test();
      }
}