

// Demonstrate method overloading.
//156 J a v a ™ 2

class OverloadDemo{
      void test()
           {
           System.out.println("No parameters");
           }

      void test(int a) // Overload test for one integer parameter.
           {
           System.out.println("a: " + a);
           }

      void test(int a, int b) // Overload test for two integer parameters.
           {
           System.out.println("a and b: " + a + " " + b);
           }

      double test(double a)  // overload test for a double parameter
             {
             System.out.println("double a: " + a);
             return a*a;
             }
}


class OverloadMethod3 {
      public static void main(String args[]) {

      OverloadDemo ob = new OverloadDemo();

      double result;

      ob.test();// call all versions of test()
      ob.test(10);
      ob.test(10, 20);
      result = ob.test(123.25);

      System.out.println("Result of ob.test(123.25): " + result);
      }
}