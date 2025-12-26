

// Define an inner class within a for loop.
//184 J a v a ™ 2

class Outer {
      int outer_x = 100;

      void test() {
           for(int i=0; i<10; i++)
              {
              class Inner
                    {
                    void display()
                         {
                         System.out.println("display: outer_x = " + outer_x);
                         }
              }
            Inner inner = new Inner();
                  inner.display();
           }
      }
}

class InnerClassDemo3 {
      public static void main(String args[]) {

      Outer outer = new Outer();
            outer.test();
      }
}