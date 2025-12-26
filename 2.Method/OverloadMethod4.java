

//158 J a v a ™ 2 :
// Automatic type conversions apply to overloading.

class OverloadDemo {
      void test()
           {
           System.out.println("No parameters");
           }

      void test(int a, int b)   // Overload test for two integer parameters.
           {
           System.out.println("a and b: " + a + " " + b);
           }

      void test(double a)  // overload test for a double parameter
           {
           System.out.println("Inside test(double) a: " + a);
           }
}


class OverloadMethod4{
      public static void main(String args[]) {

      OverloadDemo ob = new OverloadDemo();

      int i = 88;
      ob.test();
      ob.test(10, 20);
      ob.test(i); // this will invoke test(double)
      ob.test(123.2); // this will invoke test(double)
      }
}