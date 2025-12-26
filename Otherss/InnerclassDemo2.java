

// This program will not compile.
//183 J a v a ™ 2

class Outer {
      int outer_x = 100;

      void test() {
           Inner inner = new Inner();
           inner.display();
           }

      class Inner { // this is an inner class
            int y = 10; // y is local to Inner

            void display() {
                 System.out.println("display: outer_x = " + outer_x);
                 }
            }

      void showy() {
           //System.out.println(y); // error, y not known here!
           System.out.println(outer_x);
           System.out.println(test.y);
           }
}

class InnerClassDemo2 {
      public static void main(String args[]) {

      Outer outer = new Outer();
      outer.test();
      outer.showy();
      }
}